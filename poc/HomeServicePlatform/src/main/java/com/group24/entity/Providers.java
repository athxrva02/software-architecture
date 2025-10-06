package com.group24.entity;

import com.group24.enums.ProviderStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.sql.Timestamp;

@Data
@Entity(name = "Providers")
@NoArgsConstructor
@AllArgsConstructor
public class Providers {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "provider_id", unique = true, nullable = false)
    private String providerID;

    @Column(name = "created_at", nullable = false)
    private Timestamp createdAt;

    @Column(name = "name", length = 100, nullable = false)
    private String name;

    @Column(name = "email", length = 255, nullable = false, unique = true)
    private String email;

    @Column(name = "phone", length = 20, nullable = false)
    private String phone;

    @Column(name = "description", columnDefinition = "TEXT")
    private String description;

    @Column(name = "profile_pic_url", columnDefinition = "TEXT")
    private String profilePicUrl;

    @Column(name = "status", length = 10, nullable = false)
    private ProviderStatus status;

    @Column(name = "street_name", length = 100)
    private String streetName;

    @Column(name = "unit_no", length = 10)
    private String unitNo;

    @Column(name = "city", length = 50)
    private String city;

    @Column(name = "post_code", length = 20)
    private String postCode;

    @Column(name = "legal_identifier", columnDefinition = "VARCHAR DEFAULT 'UNKNOWN'", nullable = false)
    private String legalIdentifier;

    @Column(name = "iban", columnDefinition = "VARCHAR DEFAULT 'UNKNOWN'",nullable = false)
    private String iban;

    @Column(name = "chamber_of_commerce", columnDefinition = "VARCHAR DEFAULT 'UNKNOWN'",nullable = false)
    private String coc;

    @Column(name = "avg_rating", precision = 2, scale = 1)
    private BigDecimal avgRating;

    @Column(name = "review_count")
    private Integer reviewCount;

    @Column(name = "search_keywords", length = 255)
    private String searchKeywords;

}
