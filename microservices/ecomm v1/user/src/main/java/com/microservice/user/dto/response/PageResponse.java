package com.microservice.user.dto.response;

import java.util.List;

public record PageResponse<T>(

        List<T> data,

        long totalElements,

        int totalPages,

        int page,

        int size,

        boolean first,

        boolean last

) {
}
