package com.group24.stress

import io.gatling.core.Predef._
import io.gatling.http.Predef._
import scala.concurrent.duration._

class SpikeTest extends Simulation {

  val httpProtocol = http
    .baseUrl("http://localhost:8080")
    .acceptHeader("application/json")
    .contentTypeHeader("application/json")
    .userAgentHeader("Gatling Spike Test")

  // Booking payload for spike test
  val bookingPayload =
    """{
      |  "userId": #{userId},
      |  "providerId": #{providerId},
      |  "price": 150.00,
      |  "bookingDateTime": "2025-12-15T14:30:00",
      |  "city": "Amsterdam",
      |  "serviceType": "Plumbing"
    |}""".stripMargin

  // Scenario: Sudden Traffic Spike
  val spikeScenario = scenario("Sudden Traffic Spike")
    .exec(session => session
      .set("userId", scala.util.Random.nextInt(1000) + 1)
      .set("providerId", scala.util.Random.nextInt(100) + 1)
    )
    .exec(http("Spike - Create Booking")
      .post("/booking")
      .body(StringBody(bookingPayload)).asJson
      .check(status.in(201, 500, 503)) // Allow server errors during spike
    )
    .pause(500 milliseconds, 2 seconds)
    .exec(http("Spike - Get Booking")
      .get("/booking/user/#{userId}")
      .check(status.in(200, 500, 503))
    )

  // Scenario: Read-Heavy Spike
  val readSpikeScenario = scenario("Read-Heavy Spike")
    .exec(session => session
      .set("userId", scala.util.Random.nextInt(1000) + 1)
      .set("bookingId", scala.util.Random.nextInt(500) + 1)
    )
    .exec(http("Spike - Get Bookings")
      .get("/booking/user/#{userId}")
      .check(status.in(200, 404, 500))
    )
    .pause(200 milliseconds, 1 second)
    .exec(http("Spike - Get Booking by ID")
      .get("/booking/#{bookingId}")
      .check(status.in(200, 404, 500))
    )

  // Scenario: Write-Heavy Spike (Payment Burst)
  val writeSpikeScenario = scenario("Write-Heavy Spike")
    .exec(session => session
      .set("accountNum", scala.util.Random.nextInt(9000) + 1000)
      .set("providerNum", scala.util.Random.nextInt(9000) + 1000)
      .set("amount", scala.util.Random.nextDouble() * 300 + 50)
    )
    .exec(http("Spike - Create Payment")
      .post("/pay")
      .body(StringBody("""{
        "fromAccount": "NL91ABNA041716#{accountNum}",
        "toAccount": "NL12RABO012345#{providerNum}",
        "amount": #{amount},
        "provider": "Stripe"
      }""")).asJson
      .check(status.in(200, 500, 503))
    )

  // Scenario: Mixed Operations Spike
  val mixedSpikeScenario = scenario("Mixed Operations Spike")
    .exec(session => session
      .set("userId", scala.util.Random.nextInt(1000) + 1)
      .set("providerId", scala.util.Random.nextInt(100) + 1)
      .set("bookingId", scala.util.Random.nextInt(500) + 1)
      .set("operation", scala.util.Random.nextInt(4))
    )
    .doIf(session => session("operation").as[Int] == 0) {
      exec(http("Mixed - Create Booking")
        .post("/booking")
        .body(StringBody(bookingPayload)).asJson
        .check(status.in(201, 500, 503))
      )
    }
    .doIf(session => session("operation").as[Int] == 1) {
      exec(http("Mixed - Get Bookings")
        .get("/booking/user/#{userId}")
        .check(status.in(200, 500))
      )
    }
    .doIf(session => session("operation").as[Int] == 2) {
      exec(http("Mixed - Search Providers")
        .get("/providers/search?city=Amsterdam&serviceType=Plumbing")
        .check(status.in(200, 404, 500))
      )
    }
    .doIf(session => session("operation").as[Int] == 3) {
      exec(http("Mixed - Get Ratings")
        .get("/ratings")
        .check(status.in(200, 500))
      )
    }

  // Spike Load Simulation: Sudden burst of traffic
  setUp(
    // Phase 1: Normal load (baseline)
    spikeScenario.inject(
      constantUsersPerSec(10) during (30 seconds)
    ),

    // Phase 2: Sudden spike - 10x traffic increase in 10 seconds
    spikeScenario.inject(
      nothingFor(30 seconds),
      rampUsers(500) during (10 seconds)
    ),

    // Phase 3: Sustained high load
    spikeScenario.inject(
      nothingFor(40 seconds),
      constantUsersPerSec(50) during (30 seconds)
    ),

    // Phase 4: Gradual recovery
    spikeScenario.inject(
      nothingFor(70 seconds),
      rampUsers(100) during (30 seconds)
    ),

    // Read-heavy spike (concurrent with main spike)
    readSpikeScenario.inject(
      nothingFor(30 seconds),
      atOnceUsers(300),
      rampUsers(400) during (15 seconds)
    ),

    // Write-heavy spike
    writeSpikeScenario.inject(
      nothingFor(35 seconds),
      atOnceUsers(100),
      rampUsers(200) during (10 seconds)
    ),

    // Mixed operations spike
    mixedSpikeScenario.inject(
      nothingFor(30 seconds),
      atOnceUsers(200),
      rampUsers(300) during (15 seconds),
      constantUsersPerSec(30) during (20 seconds)
    )

  ).protocols(httpProtocol)
    .assertions(
      // During spike, we expect some degradation but system should not crash
      global.responseTime.max.lt(15000), // Allow higher response times during spike
      global.responseTime.percentile3.lt(8000),
      global.successfulRequests.percent.gt(75), // Accept some failures during extreme spike
      forAll.failedRequests.count.lt(500) // But not too many failures
    )
    .maxDuration(2 minutes) // Total test duration
}
