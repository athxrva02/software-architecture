package com.group24.dto.thirdparty;

public record IbanApiResponse(
        String status,
        boolean valid,
        String iban,
        String bank,
        String bic
) {}
