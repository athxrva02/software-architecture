package com.group24.service;

import com.group24.dto.NewRatingDTO;
import com.group24.entity.Ratings;
import com.group24.exceptions.CustomException;
import com.group24.repository.RatingRepository;
import com.group24.service.ratings.impl.RatingsServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.sql.Timestamp;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class RatingsServiceTest {

    @Mock
    private RatingRepository ratingRepository;

    @InjectMocks
    private RatingsServiceImpl ratingsService;

    private NewRatingDTO newRatingDTO;
    private Ratings rating;

    @BeforeEach
    void setUp() {
        newRatingDTO = new NewRatingDTO();
        newRatingDTO.setId("rating-uuid-123");
        newRatingDTO.setProvider_id("provider-1");
        newRatingDTO.setBooking_id("booking-1");
        newRatingDTO.setRating(4.5);
        newRatingDTO.setReview("Great service! Very professional.");

        rating = new Ratings();
        rating.setId("rating-uuid-123");
        rating.setProvider_id("provider-1");
        rating.setBooking_id("booking-1");
        rating.setRating(4.5);
        rating.setReview("Great service! Very professional.");
        rating.setCreatedAt(new Timestamp(System.currentTimeMillis()));
    }

    @Test
    void testGetAllRatings_Success() {
        // Arrange
        Ratings rating2 = new Ratings();
        rating2.setId("rating-uuid-456");
        rating2.setProvider_id("provider-2");
        rating2.setBooking_id("booking-2");
        rating2.setRating(5.0);
        rating2.setReview("Excellent work!");
        rating2.setCreatedAt(new Timestamp(System.currentTimeMillis()));

        List<Ratings> ratingsList = Arrays.asList(rating, rating2);
        when(ratingRepository.findAll()).thenReturn(ratingsList);

        // Act
        List<Ratings> result = ratingsService.getAllRatings();

        // Assert
        assertNotNull(result);
        assertEquals(2, result.size());
        assertEquals("rating-uuid-123", result.get(0).getId());
        assertEquals("rating-uuid-456", result.get(1).getId());

        verify(ratingRepository, times(1)).findAll();
    }

    @Test
    void testGetAllRatings_EmptyList() {
        // Arrange
        when(ratingRepository.findAll()).thenReturn(Arrays.asList());

        // Act
        List<Ratings> result = ratingsService.getAllRatings();

        // Assert
        assertNotNull(result);
        assertTrue(result.isEmpty());

        verify(ratingRepository, times(1)).findAll();
    }

    @Test
    void testAdd_Success() {
        // Arrange
        when(ratingRepository.save(any(Ratings.class))).thenReturn(rating);

        // Act
        String ratingId = ratingsService.add(newRatingDTO);

        // Assert
        assertNotNull(ratingId);
        assertEquals("rating-uuid-123", ratingId);

        verify(ratingRepository, times(1)).save(any(Ratings.class));
    }

    @Test
    void testAdd_VerifyRatingDetails() {
        // Arrange
        when(ratingRepository.save(any(Ratings.class))).thenAnswer(invocation -> {
            Ratings savedRating = invocation.getArgument(0);

            // Verify the rating object being saved has correct details
            assertEquals("provider-1", savedRating.getProvider_id());
            assertEquals("booking-1", savedRating.getBooking_id());
            assertEquals(4.5, savedRating.getRating());
            assertEquals("Great service! Very professional.", savedRating.getReview());
            assertNotNull(savedRating.getCreatedAt());

            return rating;
        });

        // Act
        String ratingId = ratingsService.add(newRatingDTO);

        // Assert
        assertNotNull(ratingId);
        verify(ratingRepository, times(1)).save(any(Ratings.class));
    }

    @Test
    void testAdd_WithMinimumRating() {
        // Arrange
        newRatingDTO.setRating(1.0);
        rating.setRating(1.0);
        when(ratingRepository.save(any(Ratings.class))).thenReturn(rating);

        // Act
        String ratingId = ratingsService.add(newRatingDTO);

        // Assert
        assertNotNull(ratingId);
        assertEquals("rating-uuid-123", ratingId);

        verify(ratingRepository, times(1)).save(any(Ratings.class));
    }

    @Test
    void testAdd_WithMaximumRating() {
        // Arrange
        newRatingDTO.setRating(5.0);
        rating.setRating(5.0);
        when(ratingRepository.save(any(Ratings.class))).thenReturn(rating);

        // Act
        String ratingId = ratingsService.add(newRatingDTO);

        // Assert
        assertNotNull(ratingId);
        assertEquals("rating-uuid-123", ratingId);

        verify(ratingRepository, times(1)).save(any(Ratings.class));
    }

    @Test
    void testAdd_WithoutReview() {
        // Arrange
        newRatingDTO.setReview(null);
        rating.setReview(null);
        when(ratingRepository.save(any(Ratings.class))).thenReturn(rating);

        // Act
        String ratingId = ratingsService.add(newRatingDTO);

        // Assert
        assertNotNull(ratingId);
        assertEquals("rating-uuid-123", ratingId);

        verify(ratingRepository, times(1)).save(any(Ratings.class));
    }

    @Test
    void testEdit_Success() {
        // Arrange
        newRatingDTO.setRating(5.0);
        newRatingDTO.setReview("Updated review - Amazing service!");

        when(ratingRepository.findById("rating-uuid-123")).thenReturn(Optional.of(rating));
        when(ratingRepository.save(any(Ratings.class))).thenReturn(rating);

        // Act
        ratingsService.edit(newRatingDTO);

        // Assert
        verify(ratingRepository, times(1)).findById("rating-uuid-123");
        verify(ratingRepository, times(1)).save(any(Ratings.class));
    }

    @Test
    void testEdit_VerifyUpdatedFields() {
        // Arrange
        newRatingDTO.setProvider_id("provider-2");
        newRatingDTO.setBooking_id("booking-2");
        newRatingDTO.setRating(3.5);
        newRatingDTO.setReview("Updated review");

        when(ratingRepository.findById("rating-uuid-123")).thenReturn(Optional.of(rating));
        when(ratingRepository.save(any(Ratings.class))).thenAnswer(invocation -> {
            Ratings updatedRating = invocation.getArgument(0);

            // Verify the updated fields
            assertEquals("provider-2", updatedRating.getProvider_id());
            assertEquals("booking-2", updatedRating.getBooking_id());
            assertEquals(3.5, updatedRating.getRating());
            assertEquals("Updated review", updatedRating.getReview());
            assertNotNull(updatedRating.getCreatedAt());

            return updatedRating;
        });

        // Act
        ratingsService.edit(newRatingDTO);

        // Assert
        verify(ratingRepository, times(1)).findById("rating-uuid-123");
        verify(ratingRepository, times(1)).save(any(Ratings.class));
    }

    @Test
    void testEdit_RatingNotFound() {
        // Arrange
        when(ratingRepository.findById("rating-uuid-999")).thenReturn(Optional.empty());

        newRatingDTO.setId("rating-uuid-999");

        // Act & Assert
        CustomException exception = assertThrows(CustomException.class,
            () -> ratingsService.edit(newRatingDTO));

        assertEquals("Rating not found", exception.getMessage());

        verify(ratingRepository, times(1)).findById("rating-uuid-999");
        verify(ratingRepository, never()).save(any(Ratings.class));
    }

    @Test
    void testEdit_ChangeRatingFromLowToHigh() {
        // Arrange
        rating.setRating(2.0);
        newRatingDTO.setRating(5.0);

        when(ratingRepository.findById("rating-uuid-123")).thenReturn(Optional.of(rating));
        when(ratingRepository.save(any(Ratings.class))).thenReturn(rating);

        // Act
        ratingsService.edit(newRatingDTO);

        // Assert
        verify(ratingRepository, times(1)).findById("rating-uuid-123");
        verify(ratingRepository, times(1)).save(any(Ratings.class));
    }

    @Test
    void testDelete_Success() {
        // Arrange
        String ratingId = "rating-uuid-123";
        doNothing().when(ratingRepository).deleteById(ratingId);

        // Act
        ratingsService.delete(ratingId);

        // Assert
        verify(ratingRepository, times(1)).deleteById(ratingId);
    }

    @Test
    void testDelete_DifferentId() {
        // Arrange
        String ratingId = "rating-uuid-456";
        doNothing().when(ratingRepository).deleteById(ratingId);

        // Act
        ratingsService.delete(ratingId);

        // Assert
        verify(ratingRepository, times(1)).deleteById(ratingId);
    }

    @Test
    void testDelete_MultipleRatings() {
        // Arrange
        String ratingId1 = "rating-uuid-123";
        String ratingId2 = "rating-uuid-456";
        doNothing().when(ratingRepository).deleteById(anyString());

        // Act
        ratingsService.delete(ratingId1);
        ratingsService.delete(ratingId2);

        // Assert
        verify(ratingRepository, times(1)).deleteById(ratingId1);
        verify(ratingRepository, times(1)).deleteById(ratingId2);
        verify(ratingRepository, times(2)).deleteById(anyString());
    }

    @Test
    void testAdd_MultipleRatings() {
        // Arrange
        NewRatingDTO rating1DTO = new NewRatingDTO();
        rating1DTO.setProvider_id("provider-1");
        rating1DTO.setBooking_id("booking-1");
        rating1DTO.setRating(4.0);
        rating1DTO.setReview("Good service");

        NewRatingDTO rating2DTO = new NewRatingDTO();
        rating2DTO.setProvider_id("provider-2");
        rating2DTO.setBooking_id("booking-2");
        rating2DTO.setRating(5.0);
        rating2DTO.setReview("Excellent service");

        Ratings savedRating1 = new Ratings();
        savedRating1.setId("rating-1");
        savedRating1.setProvider_id("provider-1");
        savedRating1.setBooking_id("booking-1");
        savedRating1.setRating(4.0);
        savedRating1.setReview("Good service");
        savedRating1.setCreatedAt(new Timestamp(System.currentTimeMillis()));

        Ratings savedRating2 = new Ratings();
        savedRating2.setId("rating-2");
        savedRating2.setProvider_id("provider-2");
        savedRating2.setBooking_id("booking-2");
        savedRating2.setRating(5.0);
        savedRating2.setReview("Excellent service");
        savedRating2.setCreatedAt(new Timestamp(System.currentTimeMillis()));

        when(ratingRepository.save(any(Ratings.class)))
            .thenReturn(savedRating1)
            .thenReturn(savedRating2);

        // Act
        String id1 = ratingsService.add(rating1DTO);
        String id2 = ratingsService.add(rating2DTO);

        // Assert
        assertNotNull(id1);
        assertNotNull(id2);
        assertEquals("rating-1", id1);
        assertEquals("rating-2", id2);

        verify(ratingRepository, times(2)).save(any(Ratings.class));
    }
}
