package com.group24.service.booking.core;

import com.group24.dto.BookingRequest;
import com.group24.dto.BookingResponse;

import java.util.List;

public interface BookingService {
    BookingResponse createBooking(BookingRequest request);
    BookingResponse getBookingById(Long bookingId);
    List<BookingResponse> getBookingsByUserId(Long userId);
    List<BookingResponse> getBookingsByProviderId(Long providerId);
    BookingResponse updateBooking(Long bookingId, BookingRequest request);
    void cancelBooking(Long bookingId);
    void completeBooking(Long bookingId);
}