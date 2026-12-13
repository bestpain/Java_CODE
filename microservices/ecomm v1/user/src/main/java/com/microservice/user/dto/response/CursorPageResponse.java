package com.microservice.user.dto.response;

import java.util.List;

public record CursorPageResponse<T>(

        List<T> data,

        Long nextCursor,

        boolean hasNext

) {
}
