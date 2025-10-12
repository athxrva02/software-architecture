package com.group24.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity(name = "verifications")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Verifications {

    @Id
    @Column(name = "provider_id", nullable = false)
    private String providerId;

    @Column(name = "iban", nullable = false)
    private String iban;

    @Column(name = "lei", nullable = false)
    private String legalIdentifier;

    @Column(name = "chamber_of_commerce", nullable = false)
    private String chamberOfCommerce;

    @Column(name = "postcode", nullable = false)
    private String postcode;

    @Column(name = "house_number", nullable = false)
    private String houseNumber;

    @Column(name = "house_number_suffix")
    private String houseNumberSuffix;

    @Column(name = "verified", nullable = false)
    private boolean verified;

}