package com.group24.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BookingRequest {
    private Long userId;
    private Long providerId;
    private BigDecimal price;
    private LocalDateTime bookingDateTime;
    private String city;
    private String serviceType;
}
