package com.group24.dto;
import lombok.Data;
import java.math.BigDecimal;


import java.util.List;

@Data
public class ServiceDTO {
    private String serviceID;
    private String serviceType;
    private BigDecimal priceHour;
    private String providerId;
}