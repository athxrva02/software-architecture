package com.group24.dto.thirdparty;

import com.fasterxml.jackson.annotation.JsonProperty;

public record BagAddress(
        String number,
        String letter,
        String postcode,
        String street,
        String city,
        String municipality,
        String province,
        @JsonProperty("freeformaddress") String freeformAddress
) {}
