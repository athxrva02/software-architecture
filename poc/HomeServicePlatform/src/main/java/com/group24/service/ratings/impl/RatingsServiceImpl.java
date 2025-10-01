package com.group24.service.ratings.impl;

import com.group24.dto.NewRatingDTO;
import com.group24.entity.Ratings;
import com.group24.exceptions.CustomException;
import com.group24.repository.RatingRepository;
import com.group24.service.ratings.core.RatingsService;
import org.springframework.stereotype.Service;

import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class RatingsServiceImpl implements RatingsService {

    private final RatingRepository ratingRepository;

    public RatingsServiceImpl(RatingRepository ratingRepository) {
        this.ratingRepository = ratingRepository;
    }


    @Override
    public List<Ratings> getAllRatings() {
        return ratingRepository.findAll();
    }

    @Override
    public String add(NewRatingDTO newRatingDTO) {
        Ratings ratings = new Ratings();
        ratings.setProvider_id(newRatingDTO.getProvider_id());
        ratings.setBooking_id(newRatingDTO.getBooking_id());
        ratings.setRating(newRatingDTO.getRating());
        ratings.setReview(newRatingDTO.getReview());
        ratings.setCreatedAt(new Timestamp(System.currentTimeMillis()));
        return ratingRepository.save(ratings).getId();
    }

    @Override
    public void edit(NewRatingDTO newRatingDTO) {
        Optional<Ratings> saved = ratingRepository.findById(newRatingDTO.getId());
        if (saved.isPresent()) {
            Ratings ratings = saved.get();
            ratings.setProvider_id(newRatingDTO.getProvider_id());
            ratings.setBooking_id(newRatingDTO.getBooking_id());
            ratings.setRating(newRatingDTO.getRating());
            ratings.setReview(newRatingDTO.getReview());
            ratings.setCreatedAt(new Timestamp(System.currentTimeMillis()));
            ratingRepository.save(ratings);
        } else {
            throw new CustomException("Rating not found");
        }
    }

    @Override
    public void delete(String id) {
        ratingRepository.deleteById(id);
    }
}
