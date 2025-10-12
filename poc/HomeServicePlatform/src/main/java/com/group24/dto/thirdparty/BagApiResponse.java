package com.group24.dto.thirdparty;


import java.util.List;

public record BagApiResponse(
        String status,
        int found,
        List<BagAddress> bag
) {}

