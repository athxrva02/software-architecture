package com.group24.service.booking.impl;

import com.group24.dto.BookingRequest;
import com.group24.dto.BookingResponse;
import com.group24.entity.Booking;
import com.group24.enums.BookingStatus;
import com.group24.exceptions.CustomException;
import com.group24.repository.BookingRepository;
import com.group24.service.booking.core.BookingService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.awt.print.Book;
import java.util.List;
import java.util.stream.Collectors;

@Service("syncBookingService")
public class SyncBookingService implements BookingService {

    private final BookingRepository bookingRepository;

    public SyncBookingService(BookingRepository bookingRepository) {
        this.bookingRepository = bookingRepository;
    }

    @Override
    @Transactional
    public BookingResponse createBooking(BookingRequest request) {
        Booking booking = new Booking(
                request.getUserId(),
                request.getProviderId(),
                request.getPrice(),
                request.getBookingDateTime(),
                request.getCity(),
                request.getServiceType()
        );

        Booking savedBooking = bookingRepository.save(booking);
        return mapToResponse(savedBooking);
    }

    @Override
    public BookingResponse getBookingById(Long bookingId) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new CustomException("Booking not found with id: " + bookingId));
        return mapToResponse(booking);
    }

    @Override
    public List<BookingResponse> getBookingsByUserId(Long userId) {
        return bookingRepository.findByUserId(userId).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<BookingResponse> getBookingsByProviderId(Long providerId) {
        return bookingRepository.findByProviderId(providerId).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public BookingResponse updateBooking(Long bookingId, BookingRequest request) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new CustomException("Booking not found with id: " + bookingId));

        booking.setPrice(request.getPrice());
        booking.setBookingDateTime(request.getBookingDateTime());
        booking.setCity(request.getCity());
        booking.setServiceType(request.getServiceType());

        Booking updatedBooking = bookingRepository.save(booking);
        return mapToResponse(updatedBooking);
    }

    @Override
    @Transactional
    public void cancelBooking(Long bookingId) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found with id: " + bookingId));
        booking.setStatus(BookingStatus.CANCELLED);
        bookingRepository.save(booking);
    }

    @Override
    public void completeBooking(Long bookingId) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found with id: " + bookingId));
        booking.setStatus(BookingStatus.COMPLETED);
        bookingRepository.save(booking);
    }

    private BookingResponse mapToResponse(Booking booking) {
        return getBookingResponse(booking);
    }

    static BookingResponse getBookingResponse(Booking booking) {
        BookingResponse response = new BookingResponse();
        response.setBookingId(booking.getBookingId());
        response.setUserId(booking.getUserId());
        response.setProviderId(booking.getProviderId());
        response.setPrice(booking.getPrice());
        response.setBookingDateTime(booking.getBookingDateTime());
        response.setCity(booking.getCity());
        response.setServiceType(booking.getServiceType());
        response.setStatus(booking.getStatus());
        response.setCreatedAt(booking.getCreatedAt());
        return response;
    }
}