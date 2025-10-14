package com.group24.stress

import io.gatling.core.Predef._
import io.gatling.http.Predef._
import scala.concurrent.duration._

class BookingStressTest extends Simulation {

  val httpProtocol = http
    .baseUrl("http://localhost:8080")
    .acceptHeader("application/json")
    .contentTypeHeader("application/json")
    .userAgentHeader("Gatling Stress Test")

  // Booking creation payload
  val bookingPayload =
    """{
      |  "userId": #{userId},
      |  "providerId": #{providerId},
      |  "price": 150.00,
      |  "bookingDateTime": "2025-12-15T14:30:00",
      |  "city": "Amsterdam",
      |  "serviceType": "Plumbing"
    |}""".stripMargin

  // Scenario 1: Create Bookings
  val createBooking = scenario("Create Booking")
    .exec(session => session
      .set("userId", scala.util.Random.nextInt(1000) + 1)
      .set("providerId", scala.util.Random.nextInt(100) + 1)
    )
    .exec(http("Create Booking Request")
      .post("/booking")
      .body(StringBody(bookingPayload)).asJson
      .check(status.is(201))
      .check(jsonPath("$.bookingId").saveAs("bookingId"))
    )
    .pause(1, 3)

  // Scenario 2: Get Booking by ID
  val getBooking = scenario("Get Booking")
    .exec(session => session
      .set("bookingId", scala.util.Random.nextInt(100) + 1)
    )
    .exec(http("Get Booking Request")
      .get("/booking/#{bookingId}")
      .check(status.in(200, 404))
    )
    .pause(1, 2)

  // Scenario 3: Get Bookings by User
  val getBookingsByUser = scenario("Get Bookings by User")
    .exec(session => session
      .set("userId", scala.util.Random.nextInt(1000) + 1)
    )
    .exec(http("Get Bookings by User Request")
      .get("/booking/user/#{userId}")
      .check(status.is(200))
    )
    .pause(1, 2)

  // Scenario 4: Get Bookings by Provider
  val getBookingsByProvider = scenario("Get Bookings by Provider")
    .exec(session => session
      .set("providerId", scala.util.Random.nextInt(100) + 1)
    )
    .exec(http("Get Bookings by Provider Request")
      .get("/booking/provider/#{providerId}")
      .check(status.is(200))
    )
    .pause(1, 2)

  // Scenario 5: Update Booking
  val updateBooking = scenario("Update Booking")
    .exec(session => session
      .set("bookingId", scala.util.Random.nextInt(100) + 1)
      .set("userId", scala.util.Random.nextInt(1000) + 1)
      .set("providerId", scala.util.Random.nextInt(100) + 1)
    )
    .exec(http("Update Booking Request")
      .put("/booking/#{bookingId}")
      .body(StringBody(bookingPayload)).asJson
      .check(status.in(200, 404))
    )
    .pause(1, 3)

  // Scenario 6: Cancel Booking
  val cancelBooking = scenario("Cancel Booking")
    .exec(session => session
      .set("bookingId", scala.util.Random.nextInt(100) + 1)
    )
    .exec(http("Cancel Booking Request")
      .delete("/booking/#{bookingId}")
      .check(status.in(204, 404))
    )
    .pause(1, 2)

  // Load Simulation: Progressive Load Test
  setUp(
    createBooking.inject(
      rampUsers(50) during (30 seconds),
      constantUsersPerSec(20) during (2 minutes)
    ),
    getBooking.inject(
      rampUsers(100) during (30 seconds),
      constantUsersPerSec(40) during (2 minutes)
    ),
    getBookingsByUser.inject(
      rampUsers(75) during (30 seconds),
      constantUsersPerSec(30) during (2 minutes)
    ),
    getBookingsByProvider.inject(
      rampUsers(75) during (30 seconds),
      constantUsersPerSec(30) during (2 minutes)
    ),
    updateBooking.inject(
      rampUsers(30) during (30 seconds),
      constantUsersPerSec(10) during (2 minutes)
    ),
    cancelBooking.inject(
      rampUsers(20) during (30 seconds),
      constantUsersPerSec(5) during (2 minutes)
    )
  ).protocols(httpProtocol)
    .assertions(
      global.responseTime.max.lt(5000),
      global.responseTime.mean.lt(2000),
      global.successfulRequests.percent.gt(95)
    )
}
