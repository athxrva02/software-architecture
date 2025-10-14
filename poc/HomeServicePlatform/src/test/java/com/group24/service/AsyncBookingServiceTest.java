package com.group24.service;

import com.group24.dto.BookingRequest;
import com.group24.dto.BookingResponse;
import com.group24.entity.Booking;
import com.group24.enums.BookingStatus;
import com.group24.repository.BookingRepository;
import com.group24.service.booking.impl.AsyncBookingService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.test.util.ReflectionTestUtils;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AsyncBookingServiceTest {

    @Mock
    private KafkaTemplate<String, BookingRequest> kafkaTemplate;

    @Mock
    private BookingRepository bookingRepository;

    @InjectMocks
    private AsyncBookingService asyncBookingService;

    private BookingRequest bookingRequest;
    private Booking booking;
    private LocalDateTime bookingDateTime;

    @BeforeEach
    void setUp() {
        // Set Kafka topic values using ReflectionTestUtils
        ReflectionTestUtils.setField(asyncBookingService, "bookingCreateTopic", "booking-create");
        ReflectionTestUtils.setField(asyncBookingService, "bookingUpdateTopic", "booking-update");
        ReflectionTestUtils.setField(asyncBookingService, "bookingCancelTopic", "booking-cancel");

        bookingDateTime = LocalDateTime.now().plusDays(1);

        bookingRequest = new BookingRequest();
        bookingRequest.setUserId(1L);
        bookingRequest.setProviderId(2L);
        bookingRequest.setPrice(new BigDecimal("150.00"));
        bookingRequest.setBookingDateTime(bookingDateTime);
        bookingRequest.setCity("Amsterdam");
        bookingRequest.setServiceType("Plumbing");

        booking = new Booking();
        booking.setBookingId(1L);
        booking.setUserId(1L);
        booking.setProviderId(2L);
        booking.setPrice(new BigDecimal("150.00"));
        booking.setBookingDateTime(bookingDateTime);
        booking.setCity("Amsterdam");
        booking.setServiceType("Plumbing");
        booking.setStatus(BookingStatus.PENDING);
        booking.setCreatedAt(LocalDateTime.now());
    }

    @Test
    void testCreateBooking_Success() {
        // Arrange
        when(kafkaTemplate.send(anyString(), any(BookingRequest.class))).thenReturn(null);

        // Act
        BookingResponse response = asyncBookingService.createBooking(bookingRequest);

        // Assert
        assertNotNull(response);
        assertEquals(1L, response.getUserId());
        assertEquals(2L, response.getProviderId());
        assertEquals(new BigDecimal("150.00"), response.getPrice());
        assertEquals("Amsterdam", response.getCity());
        assertEquals("Plumbing", response.getServiceType());
        assertEquals(BookingStatus.PENDING, response.getStatus());

        verify(kafkaTemplate, times(1)).send(eq("booking-create"), any(BookingRequest.class));
    }

    @Test
    void testCreateBooking_VerifyKafkaMessage() {
        // Arrange
        when(kafkaTemplate.send(anyString(), any(BookingRequest.class))).thenReturn(null);

        // Act
        asyncBookingService.createBooking(bookingRequest);

        // Assert
        verify(kafkaTemplate, times(1)).send(eq("booking-create"), argThat(request ->
            request.getUserId().equals(1L) &&
            request.getProviderId().equals(2L) &&
            request.getPrice().equals(new BigDecimal("150.00")) &&
            request.getCity().equals("Amsterdam") &&
            request.getServiceType().equals("Plumbing")
        ));
    }

    @Test
    void testGetBookingById_Success() {
        // Arrange
        when(bookingRepository.findById(1L)).thenReturn(Optional.of(booking));

        // Act
        BookingResponse response = asyncBookingService.getBookingById(1L);

        // Assert
        assertNotNull(response);
        assertEquals(1L, response.getBookingId());
        assertEquals(1L, response.getUserId());
        assertEquals(2L, response.getProviderId());

        verify(bookingRepository, times(1)).findById(1L);
    }

    @Test
    void testGetBookingById_NotFound() {
        // Arrange
        when(bookingRepository.findById(999L)).thenReturn(Optional.empty());

        // Act & Assert
        RuntimeException exception = assertThrows(RuntimeException.class,
            () -> asyncBookingService.getBookingById(999L));

        assertEquals("Booking not found with id: 999", exception.getMessage());
        verify(bookingRepository, times(1)).findById(999L);
    }

    @Test
    void testGetBookingsByUserId_Success() {
        // Arrange
        Booking booking2 = new Booking();
        booking2.setBookingId(2L);
        booking2.setUserId(1L);
        booking2.setProviderId(3L);
        booking2.setPrice(new BigDecimal("200.00"));
        booking2.setBookingDateTime(bookingDateTime);
        booking2.setCity("Rotterdam");
        booking2.setServiceType("Cleaning");
        booking2.setStatus(BookingStatus.CONFIRMED);
        booking2.setCreatedAt(LocalDateTime.now());

        List<Booking> bookings = Arrays.asList(booking, booking2);
        when(bookingRepository.findByUserId(1L)).thenReturn(bookings);

        // Act
        List<BookingResponse> responses = asyncBookingService.getBookingsByUserId(1L);

        // Assert
        assertNotNull(responses);
        assertEquals(2, responses.size());
        assertEquals(1L, responses.get(0).getBookingId());
        assertEquals(2L, responses.get(1).getBookingId());

        verify(bookingRepository, times(1)).findByUserId(1L);
    }

    @Test
    void testGetBookingsByProviderId_Success() {
        // Arrange
        List<Booking> bookings = Arrays.asList(booking);
        when(bookingRepository.findByProviderId(2L)).thenReturn(bookings);

        // Act
        List<BookingResponse> responses = asyncBookingService.getBookingsByProviderId(2L);

        // Assert
        assertNotNull(responses);
        assertEquals(1, responses.size());
        assertEquals(2L, responses.get(0).getProviderId());

        verify(bookingRepository, times(1)).findByProviderId(2L);
    }

    @Test
    void testUpdateBooking_Success() {
        // Arrange
        when(kafkaTemplate.send(anyString(), anyString(), any(BookingRequest.class))).thenReturn(null);

        BookingRequest updateRequest = new BookingRequest();
        updateRequest.setPrice(new BigDecimal("175.00"));
        updateRequest.setBookingDateTime(bookingDateTime.plusHours(2));
        updateRequest.setCity("Utrecht");
        updateRequest.setServiceType("Electrical");

        // Act
        BookingResponse response = asyncBookingService.updateBooking(1L, updateRequest);

        // Assert
        assertNotNull(response);
        assertEquals(1L, response.getBookingId());
        assertEquals(BookingStatus.PENDING, response.getStatus());

        verify(kafkaTemplate, times(1)).send(eq("booking-update"), eq("1"), any(BookingRequest.class));
    }

    @Test
    void testUpdateBooking_VerifyKafkaMessage() {
        // Arrange
        when(kafkaTemplate.send(anyString(), anyString(), any(BookingRequest.class))).thenReturn(null);

        BookingRequest updateRequest = new BookingRequest();
        updateRequest.setPrice(new BigDecimal("175.00"));
        updateRequest.setBookingDateTime(bookingDateTime);
        updateRequest.setCity("Utrecht");
        updateRequest.setServiceType("Electrical");

        // Act
        asyncBookingService.updateBooking(1L, updateRequest);

        // Assert
        verify(kafkaTemplate, times(1)).send(
            eq("booking-update"),
            eq("1"),
            argThat(request ->
                request.getPrice().equals(new BigDecimal("175.00")) &&
                request.getCity().equals("Utrecht") &&
                request.getServiceType().equals("Electrical")
            )
        );
    }

    @Test
    void testCancelBooking_Success() {
        // Arrange
        when(kafkaTemplate.send(anyString(), anyString(), any(BookingRequest.class))).thenReturn(null);

        // Act
        asyncBookingService.cancelBooking(1L);

        // Assert
        verify(kafkaTemplate, times(1)).send(
            eq("booking-cancel"),
            eq("1"),
            any(BookingRequest.class)
        );
    }

    @Test
    void testCancelBooking_VerifyKafkaMessage() {
        // Arrange
        when(kafkaTemplate.send(anyString(), anyString(), any(BookingRequest.class))).thenReturn(null);

        // Act
        asyncBookingService.cancelBooking(5L);

        // Assert
        verify(kafkaTemplate, times(1)).send(
            eq("booking-cancel"),
            eq("5"),
            argThat(request -> request.getUserId().equals(5L))
        );
    }
}
