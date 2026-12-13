package com.microservice.user.dto.response;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

public record OrderDto(UUID id, Long userId,
                       Instant createdAt,
                       String productName,
                       BigDecimal amount) {
}
