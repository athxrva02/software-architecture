package com.group24.controller;

import com.group24.dto.BookingRequest;
import com.group24.dto.BookingResponse;
import com.group24.factory.BookingServiceFactory;
import com.group24.service.booking.core.BookingService;
import lombok.extern.log4j.Log4j2;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/booking")
@Log4j2
public class BookingController {

    private final BookingServiceFactory serviceFactory;

    public BookingController(BookingServiceFactory serviceFactory) {
        this.serviceFactory = serviceFactory;
    }

    @PostMapping
    public ResponseEntity<BookingResponse> createBooking(@RequestBody BookingRequest request) {
        BookingService service = serviceFactory.getBookingService();
        BookingResponse response = service.createBooking(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PostMapping("/confirm/{booking_id}")
    public ResponseEntity<BookingResponse> confirmStatus(@PathVariable Long booking_id) {
        BookingService service = serviceFactory.getBookingService();
        service.completeBooking(booking_id);
        return ResponseEntity.status(HttpStatus.OK).build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<BookingResponse> getBooking(@PathVariable Long id) {
        BookingService service = serviceFactory.getBookingService();
        BookingResponse response = service.getBookingById(id);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<BookingResponse>> getBookingsByUser(@PathVariable Long userId) {
        BookingService service = serviceFactory.getBookingService();
        List<BookingResponse> bookings = service.getBookingsByUserId(userId);
        return ResponseEntity.ok(bookings);
    }

    @GetMapping("/provider/{providerId}")
    public ResponseEntity<List<BookingResponse>> getBookingsByProvider(@PathVariable Long providerId) {
        BookingService service = serviceFactory.getBookingService();
        List<BookingResponse> bookings = service.getBookingsByProviderId(providerId);
        return ResponseEntity.ok(bookings);
    }

    @PutMapping("/{id}")
    public ResponseEntity<BookingResponse> updateBooking(
            @PathVariable Long id,
            @RequestBody BookingRequest request) {
        BookingService service = serviceFactory.getBookingService();
        BookingResponse response = service.updateBooking(id, request);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> cancelBooking(@PathVariable Long id) {
        BookingService service = serviceFactory.getBookingService();
        service.cancelBooking(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/architecture")
    public ResponseEntity<String> getCurrentArchitecture() {
        return ResponseEntity.ok("Current Architecture: " + serviceFactory.getCurrentArchitecture());
    }
}
