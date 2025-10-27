package com.group24.kafka;

import com.group24.dto.BookingRequest;
import com.group24.entity.Booking;
import com.group24.enums.BookingStatus;
import com.group24.repository.BookingRepository;
import lombok.extern.log4j.Log4j2;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@Log4j2
public class BookingEventConsumer {

    private final BookingRepository bookingRepository;

    public BookingEventConsumer(BookingRepository bookingRepository) {
        this.bookingRepository = bookingRepository;
    }

    @KafkaListener(topics = "${kafka.topic.booking-create:booking-create}",
            groupId = "${kafka.consumer.group-id:booking-group}")
    @Transactional
    public void consumeBookingCreate(BookingRequest request) {
        try {
            Booking booking = new Booking(
                    request.getUserId(),
                    request.getProviderId(),
                    request.getPrice(),
                    request.getBookingDateTime(),
                    request.getCity(),
                    request.getServiceType()
            );

            bookingRepository.save(booking);
            log.info("Booking created via Kafka: {}", booking.getBookingId());
        } catch (Exception e) {
            log.error("Error processing booking create event: {}", e.getMessage());
        }
    }

    @KafkaListener(topics = "${kafka.topic.booking-update:booking-update}",
            groupId = "${kafka.consumer.group-id:booking-group}")
    @Transactional
    public void consumeBookingUpdate(BookingRequest request) {
        // Implementation for update event
        log.info("Booking update event received");
    }

    @KafkaListener(topics = "${kafka.topic.booking-cancel:booking-cancel}",
            groupId = "${kafka.consumer.group-id:booking-group}")
    @Transactional
    public void consumeBookingCancel(BookingRequest request) {
        try {
            Long bookingId = request.getUserId(); // bookingId passed via userId field
            Booking booking = bookingRepository.findById(bookingId)
                    .orElseThrow(() -> new RuntimeException("Booking not found"));

            booking.setStatus(BookingStatus.CANCELLED);
            bookingRepository.save(booking);
            log.info("Booking cancelled via Kafka: {}", bookingId);
        } catch (Exception e) {
            log.error("Error processing booking cancel event: {}", e.getMessage());
        }
    }

    @KafkaListener(topics = "${kafka.topic.booking-complete:booking-complete}",
            groupId = "${kafka.consumer.group-id:booking-group}")
    @Transactional
    public void consumeBookingComplete(BookingRequest request) {
        try {
            Long bookingId = request.getUserId(); // bookingId passed via userId field
            Booking booking = bookingRepository.findById(bookingId)
                    .orElseThrow(() -> new RuntimeException("Booking not found"));

            booking.setStatus(BookingStatus.COMPLETED);
            bookingRepository.save(booking);
            log.info("Booking completed via Kafka: {}", bookingId);
        } catch (Exception e) {
            log.error("Error processing booking complete event: {}", e.getMessage());
        }
    }
}