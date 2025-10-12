package com.group24.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class VerificationRequestDTO {
    private String provider_id;
    private String legal_identifier;
    private String iban;
    private String chamberOfCommerce;
    private String postcode;
    private String houseNumber;
    private String houseNumberSuffix;
}
