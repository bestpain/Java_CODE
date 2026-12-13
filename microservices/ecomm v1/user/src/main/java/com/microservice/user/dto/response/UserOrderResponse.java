package com.microservice.user.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

public record UserOrderResponse(@JsonProperty("id") UUID orderId, BigDecimal amount, String productName,
                                Instant createdAt,
                                Long userId) {
}
