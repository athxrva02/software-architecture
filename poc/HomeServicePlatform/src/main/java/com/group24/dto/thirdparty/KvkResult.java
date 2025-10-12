package com.group24.dto.thirdparty;

import com.fasterxml.jackson.annotation.JsonProperty;

public record KvkResult(
        @JsonProperty("kvk_number") String kvkNumber,
        String name,
        String street,
        @JsonProperty("house_number") String houseNumber,
        @JsonProperty("postcode") String postcode,
        String city,
        @JsonProperty("freeformaddress") String freeformAddress
) {}
