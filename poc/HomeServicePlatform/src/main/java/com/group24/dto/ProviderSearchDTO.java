package com.group24.dto;

import lombok.Data;
import java.math.BigDecimal;
import java.sql.Timestamp;


@Data
public class ProviderSearchDTO {
    private String providerID;
    private Timestamp createdAt;
    private String name;
    private String email;
    private String phone;
    private String description;
    private String profilePicUrl;
    private String status;
    private String streetName;
    private String unitNo;
    private String city;
    private String postCode;
    private BigDecimal avgRating;
    private Integer reviewCount;
    private String searchKeywords;
    private String tags;
    private String serviceType;
    private BigDecimal price;

    public ProviderSearchDTO(
        String providerID,
        Timestamp createdAt,
        String name,
        String email,
        String phone,
        String description,
        String profilePicUrl,
        String status,
        String streetName,
        String unitNo,
        String city,
        String postCode,
        BigDecimal avgRating,
        Integer reviewCount,
        String searchKeywords,
        String tags,
        String serviceType,
        BigDecimal price
    ) {
        this.providerID = providerID;
        this.createdAt = createdAt;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.description = description;
        this.profilePicUrl = profilePicUrl;
        this.status = status;
        this.streetName = streetName;
        this.unitNo = unitNo;
        this.city = city;
        this.postCode = postCode;
        this.avgRating = avgRating;
        this.reviewCount = reviewCount;
        this.searchKeywords = searchKeywords;
        this.tags = tags;
        this.serviceType = serviceType;
        this.price = price;
    }
}
