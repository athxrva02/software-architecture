package com.group24.service;

import com.group24.dto.BookingRequest;
import com.group24.dto.BookingResponse;
import com.group24.entity.Booking;
import com.group24.enums.BookingStatus;
import com.group24.exceptions.CustomException;
import com.group24.repository.BookingRepository;
import com.group24.service.booking.impl.SyncBookingService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class SyncBookingServiceTest {

    @Mock
    private BookingRepository bookingRepository;

    @InjectMocks
    private SyncBookingService syncBookingService;

    private BookingRequest bookingRequest;
    private Booking booking;
    private LocalDateTime bookingDateTime;

    @BeforeEach
    void setUp() {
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
        when(bookingRepository.save(any(Booking.class))).thenReturn(booking);

        // Act
        BookingResponse response = syncBookingService.createBooking(bookingRequest);

        // Assert
        assertNotNull(response);
        assertEquals(1L, response.getBookingId());
        assertEquals(1L, response.getUserId());
        assertEquals(2L, response.getProviderId());
        assertEquals(new BigDecimal("150.00"), response.getPrice());
        assertEquals("Amsterdam", response.getCity());
        assertEquals("Plumbing", response.getServiceType());
        assertEquals(BookingStatus.PENDING, response.getStatus());

        verify(bookingRepository, times(1)).save(any(Booking.class));
    }

    @Test
    void testGetBookingById_Success() {
        // Arrange
        when(bookingRepository.findById(1L)).thenReturn(Optional.of(booking));

        // Act
        BookingResponse response = syncBookingService.getBookingById(1L);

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
        CustomException exception = assertThrows(CustomException.class,
            () -> syncBookingService.getBookingById(999L));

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
        List<BookingResponse> responses = syncBookingService.getBookingsByUserId(1L);

        // Assert
        assertNotNull(responses);
        assertEquals(2, responses.size());
        assertEquals(1L, responses.get(0).getBookingId());
        assertEquals(2L, responses.get(1).getBookingId());

        verify(bookingRepository, times(1)).findByUserId(1L);
    }

    @Test
    void testGetBookingsByUserId_EmptyList() {
        // Arrange
        when(bookingRepository.findByUserId(1L)).thenReturn(Arrays.asList());

        // Act
        List<BookingResponse> responses = syncBookingService.getBookingsByUserId(1L);

        // Assert
        assertNotNull(responses);
        assertTrue(responses.isEmpty());

        verify(bookingRepository, times(1)).findByUserId(1L);
    }

    @Test
    void testGetBookingsByProviderId_Success() {
        // Arrange
        List<Booking> bookings = Arrays.asList(booking);
        when(bookingRepository.findByProviderId(2L)).thenReturn(bookings);

        // Act
        List<BookingResponse> responses = syncBookingService.getBookingsByProviderId(2L);

        // Assert
        assertNotNull(responses);
        assertEquals(1, responses.size());
        assertEquals(2L, responses.get(0).getProviderId());

        verify(bookingRepository, times(1)).findByProviderId(2L);
    }

    @Test
    void testUpdateBooking_Success() {
        // Arrange
        when(bookingRepository.findById(1L)).thenReturn(Optional.of(booking));

        BookingRequest updateRequest = new BookingRequest();
        updateRequest.setPrice(new BigDecimal("175.00"));
        updateRequest.setBookingDateTime(bookingDateTime.plusHours(2));
        updateRequest.setCity("Utrecht");
        updateRequest.setServiceType("Electrical");

        Booking updatedBooking = new Booking();
        updatedBooking.setBookingId(1L);
        updatedBooking.setUserId(1L);
        updatedBooking.setProviderId(2L);
        updatedBooking.setPrice(new BigDecimal("175.00"));
        updatedBooking.setBookingDateTime(bookingDateTime.plusHours(2));
        updatedBooking.setCity("Utrecht");
        updatedBooking.setServiceType("Electrical");
        updatedBooking.setStatus(BookingStatus.PENDING);
        updatedBooking.setCreatedAt(LocalDateTime.now());

        when(bookingRepository.save(any(Booking.class))).thenReturn(updatedBooking);

        // Act
        BookingResponse response = syncBookingService.updateBooking(1L, updateRequest);

        // Assert
        assertNotNull(response);
        assertEquals(new BigDecimal("175.00"), response.getPrice());
        assertEquals("Utrecht", response.getCity());
        assertEquals("Electrical", response.getServiceType());

        verify(bookingRepository, times(1)).findById(1L);
        verify(bookingRepository, times(1)).save(any(Booking.class));
    }

    @Test
    void testUpdateBooking_NotFound() {
        // Arrange
        when(bookingRepository.findById(999L)).thenReturn(Optional.empty());

        BookingRequest updateRequest = new BookingRequest();
        updateRequest.setPrice(new BigDecimal("175.00"));
        updateRequest.setBookingDateTime(bookingDateTime);
        updateRequest.setCity("Utrecht");
        updateRequest.setServiceType("Electrical");

        // Act & Assert
        CustomException exception = assertThrows(CustomException.class,
            () -> syncBookingService.updateBooking(999L, updateRequest));

        assertEquals("Booking not found with id: 999", exception.getMessage());
        verify(bookingRepository, times(1)).findById(999L);
        verify(bookingRepository, never()).save(any(Booking.class));
    }

    @Test
    void testCancelBooking_Success() {
        // Arrange
        when(bookingRepository.findById(1L)).thenReturn(Optional.of(booking));
        when(bookingRepository.save(any(Booking.class))).thenReturn(booking);

        // Act
        syncBookingService.cancelBooking(1L);

        // Assert
        verify(bookingRepository, times(1)).findById(1L);
        verify(bookingRepository, times(1)).save(any(Booking.class));
        assertEquals(BookingStatus.CANCELLED, booking.getStatus());
    }

    @Test
    void testCancelBooking_NotFound() {
        // Arrange
        when(bookingRepository.findById(999L)).thenReturn(Optional.empty());

        // Act & Assert
        RuntimeException exception = assertThrows(RuntimeException.class,
            () -> syncBookingService.cancelBooking(999L));

        assertEquals("Booking not found with id: 999", exception.getMessage());
        verify(bookingRepository, times(1)).findById(999L);
        verify(bookingRepository, never()).save(any(Booking.class));
    }
}
