package com.group24.service.ratings.core;

import com.group24.dto.NewRatingDTO;
import com.group24.entity.Ratings;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface RatingsService {
    List<Ratings> getAllRatings();
    String add(NewRatingDTO newRatingDTO);
    void edit(NewRatingDTO newRatingDTO);
    void delete(String id);
}
