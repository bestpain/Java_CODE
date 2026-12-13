package com.microservice.orders.dto.response;

import com.microservice.orders.entity.Order;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.UUID;

public record OrderResponse(UUID id, BigDecimal amount, String productName, Instant createdAt, Long userId) {

    public static List<OrderResponse> from(List<Order> orders){
        return orders.stream().map(order -> {
            return new OrderResponse(order.getId(), order.getAmount(), order.getProductName(), order.getCreatedAt(), order.getUserId());
        }).toList();
    }
}
