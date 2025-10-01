package com.group24.controller;

import com.group24.dto.NewRatingDTO;
import com.group24.service.ratings.core.RatingsService;
import com.group24.utils.CommonResponse;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import static com.group24.utils.Constants.ERROR;
import static com.group24.utils.Constants.SUCCESS;

@RestController
@RequestMapping("/ratings")
@Log4j2
public class RatingController {

    @Autowired
    private RatingsService ratingsService;

    @GetMapping()
    public CommonResponse getAllRatings() {
        try {
            return new CommonResponse(SUCCESS, ratingsService.getAllRatings(), "Fetched all ratings");
        } catch (Exception e) {
            log.error("Error while fetching all ratings: {}", e.getMessage(), e);
            return new CommonResponse(ERROR, e.getMessage(), "Fetched all ratings");
        }
    }

    @PostMapping()
    public CommonResponse add(NewRatingDTO newRatingDTO) {
        try {
            return new CommonResponse(SUCCESS, ratingsService.add(newRatingDTO), "Rating added successfully.");
        } catch (Exception e) {
            log.info("Error occurred in adding rating: {}", e.getMessage(), e);
            return new CommonResponse(ERROR, null, "Error occurred in adding rating: " + e.getMessage());
        }
    }

    @PutMapping()
    public CommonResponse edit(NewRatingDTO newRatingDTO) {
        try {
            ratingsService.edit(newRatingDTO);
            return new CommonResponse(SUCCESS, null, "Rating edited successfully.");
        } catch (Exception e) {
            log.info("Error occurred in editing rating: {}", e.getMessage(), e);
            return new CommonResponse(ERROR, null, "Error occurred in editing rating: " + e.getMessage());
        }
    }

    @DeleteMapping("/{rating_id}")
    public CommonResponse delete(@PathVariable("rating_id") String id) {
        try {
            ratingsService.delete(id);
            return new CommonResponse(SUCCESS, null, "Rating deleted successfully.");
        } catch (Exception e) {
            log.info("Error occurred in deleting rating: {}", e.getMessage(), e);
            return new CommonResponse(ERROR, null, "Error occurred in deleting rating: " + e.getMessage());
        }
    }
}
