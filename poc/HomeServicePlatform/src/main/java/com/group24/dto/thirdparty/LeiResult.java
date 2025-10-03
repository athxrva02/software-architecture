package com.group24.dto.thirdparty;

import com.fasterxml.jackson.annotation.JsonProperty;

public record LeiResult(
        String lei,
        @JsonProperty("company_name") String companyName,
        String street,
        @JsonProperty("house_number") String houseNumber,
        String postcode,
        String city,
        String country,
        @JsonProperty("country_code") String countryCode,
        @JsonProperty("freeformaddress") String freeformAddress
) {}
