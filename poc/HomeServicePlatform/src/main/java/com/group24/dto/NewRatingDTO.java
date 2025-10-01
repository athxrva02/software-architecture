package com.group24.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class NewRatingDTO {

    private String id;
    private String provider_id;
    private String booking_id;
    private Double rating;
    private String review;
}
