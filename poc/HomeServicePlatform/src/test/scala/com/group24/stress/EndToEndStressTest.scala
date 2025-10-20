package com.group24.stress

import io.gatling.core.Predef._
import io.gatling.http.Predef._
import scala.concurrent.duration._

class EndToEndStressTest extends Simulation {

  val httpProtocol = http
    .baseUrl("http://localhost:8080")
    .acceptHeader("application/json")
    .contentTypeHeader("application/json")
    .userAgentHeader("Gatling End-to-End Test")

  // Realistic User Journey: Browse → Book → Pay → Rate
  val completeUserJourney = scenario("Complete User Journey")
    .exec(session => session
      .set("userId", scala.util.Random.nextInt(1000) + 1)
      .set("providerId", scala.util.Random.nextInt(100) + 1)
      .set("serviceType", List("Plumbing", "Electrical", "Cleaning", "Carpentry")(scala.util.Random.nextInt(4)))
      .set("city", List("Amsterdam", "Rotterdam", "Utrecht", "The Hague")(scala.util.Random.nextInt(4)))
      .set("price", scala.util.Random.nextDouble() * 300 + 50)
    )

    // Step 1: Search for providers (GET provider/search)
    .exec(http("Search Providers")
      .get("/providers/search?city=#{city}&serviceType=#{serviceType}")
      .check(status.in(200, 404))
    )
    .pause(2, 5)

    // Step 2: View provider details
    .exec(http("View Provider Details")
      .get("/provider/details?provider_id=#{providerId}")
      .check(status.in(200, 404))
    )
    .pause(2, 4)

    // Step 3: Create a booking
    .exec(http("Create Booking")
      .post("/booking")
      .body(StringBody("""{
        "userId": #{userId},
        "providerId": #{providerId},
        "price": #{price},
        "bookingDateTime": "2025-12-20T10:00:00",
        "city": "#{city}",
        "serviceType": "#{serviceType}"
      }""")).asJson
      .check(status.is(201))
      .check(jsonPath("$.bookingId").saveAs("bookingId"))
    )
    .pause(1, 3)

    // Step 4: Process payment
    .exec(session => session
      .set("accountNum", scala.util.Random.nextInt(9000) + 1000)
      .set("providerAccountNum", scala.util.Random.nextInt(9000) + 1000)
      .set("paymentProvider", if (scala.util.Random.nextBoolean()) "Stripe" else "PayPal")
    )
    .exec(http("Process Payment")
      .post("/pay")
      .body(StringBody("""{
        "fromAccount": "NL91ABNA041716#{accountNum}",
        "toAccount": "NL12RABO012345#{providerAccountNum}",
        "amount": #{price},
        "provider": "#{paymentProvider}"
      }""")).asJson
      .check(status.is(200))
      .check(jsonPath("$.data").saveAs("paymentId"))
    )
    .pause(1, 2)

    // Step 5: Submit rating
    .exec(session => session
      .set("rating", scala.util.Random.nextDouble() * 2 + 3) // Rating between 3.0 and 5.0
      .set("reviewTexts", List(
        "Great service!",
        "Very professional and timely.",
        "Excellent work, highly recommend!",
        "Good quality service.",
        "Satisfied with the work done."
      )(scala.util.Random.nextInt(5)))
    )
    .exec(http("Submit Rating")
      .post("/ratings")
      .formParam("provider_id", "#{providerId}")
      .formParam("booking_id", "#{bookingId}")
      .formParam("rating", "#{rating}")
      .formParam("review", "#{reviewTexts}")
      .check(status.is(200))
    )
    .pause(1, 2)

    // Step 6: View own bookings
    .exec(http("View My Bookings")
      .get("/booking/user/#{userId}")
      .check(status.is(200))
    )

  // Mixed Load Scenarios
  val browseOnly = scenario("Browse Only")
    .exec(session => session
      .set("city", List("Amsterdam", "Rotterdam", "Utrecht")(scala.util.Random.nextInt(3)))
      .set("serviceType", List("Plumbing", "Electrical", "Cleaning")(scala.util.Random.nextInt(3)))
      .set("providerId", scala.util.Random.nextInt(100) + 1)
    )
    .exec(http("Search Providers")
      .get("/providers/search?city=#{city}&serviceType=#{serviceType}")
      .check(status.in(200, 404))
    )
    .pause(2, 4)
    .exec(http("View Provider Details")
      .get("/provider/details?provider_id=#{providerId}")
      .check(status.in(200, 404))
    )
    .pause(2, 5)

  val bookingOnly = scenario("Booking Only")
    .exec(session => session
      .set("userId", scala.util.Random.nextInt(1000) + 1)
      .set("providerId", scala.util.Random.nextInt(100) + 1)
      .set("price", scala.util.Random.nextDouble() * 300 + 50)
      .set("city", "Amsterdam")
      .set("serviceType", "Plumbing")
    )
    .exec(http("Create Booking")
      .post("/booking")
      .body(StringBody("""{
        "userId": #{userId},
        "providerId": #{providerId},
        "price": #{price},
        "bookingDateTime": "2025-12-20T10:00:00",
        "city": "#{city}",
        "serviceType": "#{serviceType}"
      }""")).asJson
      .check(status.is(201))
    )

  // Load Simulation: Realistic User Behavior
  setUp(
    completeUserJourney.inject(
      rampUsers(30) during (1 minute),
      constantUsersPerSec(10) during (2 minutes),
      rampUsers(50) during (1 minute)
    ),
    browseOnly.inject(
      rampUsers(100) during (1 minute),
      constantUsersPerSec(30) during (2 minutes)
    ),
    bookingOnly.inject(
      rampUsers(40) during (1 minute),
      constantUsersPerSec(15) during (2 minutes)
    )
  ).protocols(httpProtocol)
    .assertions(
      global.responseTime.max.lt(8000),
      global.responseTime.mean.lt(3000),
      global.responseTime.percentile3.lt(5000),
      global.successfulRequests.percent.gt(90),
      forAll.failedRequests.count.lt(50)
    )
}
