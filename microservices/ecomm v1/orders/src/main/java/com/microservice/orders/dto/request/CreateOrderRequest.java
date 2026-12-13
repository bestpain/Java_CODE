package com.microservice.orders.dto.request;

import java.math.BigDecimal;
import java.time.Instant;

public record CreateOrderRequest(Long userId,
                                 Instant createdAt,
                                 String productName,
                                 BigDecimal amount) {
}
