package com.microservice.user.dto.response;

import java.util.List;
import java.util.Map;

public record CursorUserOrderResponse<T, R>(

        Map<T, List<R>> data,

        Long nextCursor,

        boolean hasNext

) {
}


