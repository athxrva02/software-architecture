package com.group24.dto.thirdparty;

import java.util.List;

public record KvkApiResponse(
        String status,
        int found,
        List<KvkResult> kvk
) {}

