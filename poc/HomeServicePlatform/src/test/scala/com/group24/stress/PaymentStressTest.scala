package com.group24.stress

import io.gatling.core.Predef._
import io.gatling.http.Predef._
import scala.concurrent.duration._

class PaymentStressTest extends Simulation {

  val httpProtocol = http
    .baseUrl("http://localhost:8080")
    .acceptHeader("application/json")
    .contentTypeHeader("application/json")
    .userAgentHeader("Gatling Stress Test - Payment")

  // Payment creation payload
  val paymentPayload =
    """{
      |  "fromAccount": "NL91ABNA041716#{accountNum}",
      |  "toAccount": "NL12RABO012345#{providerNum}",
      |  "amount": #{amount},
      |  "provider": "#{paymentProvider}"
    |}""".stripMargin

  // Scenario 1: Create Payment with Stripe
  val createPaymentStripe = scenario("Create Payment - Stripe")
    .exec(session => session
      .set("accountNum", scala.util.Random.nextInt(9000) + 1000)
      .set("providerNum", scala.util.Random.nextInt(9000) + 1000)
      .set("amount", scala.util.Random.nextDouble() * 500 + 50)
      .set("paymentProvider", "Stripe")
    )
    .exec(http("Create Payment Request - Stripe")
      .post("/pay")
      .body(StringBody(paymentPayload)).asJson
      .check(status.is(200))
      .check(jsonPath("$.data").saveAs("paymentId"))
      .check(jsonPath("$.status").is("success"))
    )
    .pause(1, 2)

  // Scenario 2: Create Payment with PayPal
  val createPaymentPayPal = scenario("Create Payment - PayPal")
    .exec(session => session
      .set("accountNum", scala.util.Random.nextInt(9000) + 1000)
      .set("providerNum", scala.util.Random.nextInt(9000) + 1000)
      .set("amount", scala.util.Random.nextDouble() * 500 + 50)
      .set("paymentProvider", "PayPal")
    )
    .exec(http("Create Payment Request - PayPal")
      .post("/pay")
      .body(StringBody(paymentPayload)).asJson
      .check(status.is(200))
      .check(jsonPath("$.data").saveAs("paymentId"))
      .check(jsonPath("$.status").is("success"))
    )
    .pause(1, 2)

  // Scenario 3: Get Payment Status
  val getPaymentStatus = scenario("Get Payment Status")
    .exec(session => session
      .set("paymentId", java.util.UUID.randomUUID().toString)
    )
    .exec(http("Get Payment Status Request")
      .get("/pay/#{paymentId}")
      .check(status.in(200, 404))
    )
    .pause(500 milliseconds, 2 seconds)

  // Scenario 4: High-Value Payments
  val createHighValuePayment = scenario("Create High-Value Payment")
    .exec(session => session
      .set("accountNum", scala.util.Random.nextInt(9000) + 1000)
      .set("providerNum", scala.util.Random.nextInt(9000) + 1000)
      .set("amount", scala.util.Random.nextDouble() * 5000 + 1000)
      .set("paymentProvider", if (scala.util.Random.nextBoolean()) "Stripe" else "PayPal")
    )
    .exec(http("Create High-Value Payment Request")
      .post("/pay")
      .body(StringBody(paymentPayload)).asJson
      .check(status.is(200))
      .check(jsonPath("$.status").is("success"))
    )
    .pause(1, 3)

  // Scenario 5: Rapid Payment Requests (Simulating Payment Burst)
  val rapidPayments = scenario("Rapid Payment Requests")
    .exec(session => session
      .set("accountNum", scala.util.Random.nextInt(9000) + 1000)
      .set("providerNum", scala.util.Random.nextInt(9000) + 1000)
      .set("amount", scala.util.Random.nextDouble() * 200 + 25)
      .set("paymentProvider", "Stripe")
    )
    .exec(http("Rapid Payment Request")
      .post("/pay")
      .body(StringBody(paymentPayload)).asJson
      .check(status.is(200))
    )
    .pause(100 milliseconds, 500 milliseconds)

  // Load Simulation: Payment System Stress Test
  setUp(
    createPaymentStripe.inject(
      rampUsers(50) during (20 seconds),
      constantUsersPerSec(15) during (1 minute),
      rampUsers(100) during (30 seconds)
    ),
    createPaymentPayPal.inject(
      rampUsers(50) during (20 seconds),
      constantUsersPerSec(15) during (1 minute),
      rampUsers(100) during (30 seconds)
    ),
    getPaymentStatus.inject(
      rampUsers(100) during (20 seconds),
      constantUsersPerSec(30) during (1 minute),
      rampUsers(150) during (30 seconds)
    ),
    createHighValuePayment.inject(
      rampUsers(20) during (30 seconds),
      constantUsersPerSec(5) during (1 minute)
    ),
    rapidPayments.inject(
      nothingFor(30 seconds),
      atOnceUsers(50),
      rampUsers(100) during (20 seconds)
    )
  ).protocols(httpProtocol)
    .assertions(
      global.responseTime.max.lt(6000),
      global.responseTime.mean.lt(2500),
      global.responseTime.percentile3.lt(4000),
      global.successfulRequests.percent.gt(98),
      forAll.failedRequests.count.lt(10)
    )
}
