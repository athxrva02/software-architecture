package com.group24.service.booking.impl;

import com.group24.dto.BookingRequest;
import com.group24.dto.BookingResponse;
import com.group24.entity.Booking;
import com.group24.enums.BookingStatus;
import com.group24.repository.BookingRepository;
import com.group24.service.booking.core.BookingService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service("asyncBookingService")
public class AsyncBookingService implements BookingService {

    private final KafkaTemplate<String, BookingRequest> kafkaTemplate;
    private final BookingRepository bookingRepository;

    @Value("${kafka.topic.booking-create:booking-create}")
    private String bookingCreateTopic;

    @Value("${kafka.topic.booking-update:booking-update}")
    private String bookingUpdateTopic;

    @Value("${kafka.topic.booking-cancel:booking-cancel}")
    private String bookingCancelTopic;

    public AsyncBookingService(KafkaTemplate<String, BookingRequest> kafkaTemplate,
                               BookingRepository bookingRepository) {
        this.kafkaTemplate = kafkaTemplate;
        this.bookingRepository = bookingRepository;
    }

    @Override
    public BookingResponse createBooking(BookingRequest request) {
        // Send to Kafka - asynchronous processing
        kafkaTemplate.send(bookingCreateTopic, request);

        // Return immediate response (booking will be processed asynchronously)
        BookingResponse response = new BookingResponse();
        response.setUserId(request.getUserId());
        response.setProviderId(request.getProviderId());
        response.setPrice(request.getPrice());
        response.setBookingDateTime(request.getBookingDateTime());
        response.setCity(request.getCity());
        response.setServiceType(request.getServiceType());
        response.setStatus(BookingStatus.PENDING);
        return response;
    }

    @Override
    public BookingResponse getBookingById(Long bookingId) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found with id: " + bookingId));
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
    public BookingResponse updateBooking(Long bookingId, BookingRequest request) {
        kafkaTemplate.send(bookingUpdateTopic, String.valueOf(bookingId), request);

        BookingResponse response = new BookingResponse();
        response.setBookingId(bookingId);
        response.setStatus(BookingStatus.PENDING);
        return response;
    }

    @Override
    public void cancelBooking(Long bookingId) {
        BookingRequest cancelRequest = new BookingRequest();
        cancelRequest.setUserId(bookingId); // Using userId field to pass bookingId
        kafkaTemplate.send(bookingCancelTopic, String.valueOf(bookingId), cancelRequest);
    }

    private BookingResponse mapToResponse(Booking booking) {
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