package com.group24.dto.thirdparty;


import java.util.List;

public record LeiApiResponse(
        String status,
        int found,
        List<LeiResult> lei
) {}

