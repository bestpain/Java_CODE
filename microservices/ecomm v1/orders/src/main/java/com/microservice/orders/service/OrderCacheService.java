package com.microservice.orders.service;

import com.microservice.orders.dto.response.OrderResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderCacheService {

    private final RedisTemplate<String, Object> redisTemplate;

    private static final String KEY_PREFIX = "user-orders:";

    public void put(
            Long userId,
            List<OrderResponse> orders) {

        redisTemplate.opsForValue().set(
                KEY_PREFIX + userId,
                orders,
                Duration.ofMinutes(30)
        );
    }

    @SuppressWarnings("unchecked")
    public List<OrderResponse> get(Long userId) {

        Object value =
                redisTemplate.opsForValue()
                        .get(KEY_PREFIX + userId);

        if (value == null) {
            return null;
        }

        return (List<OrderResponse>) value;
    }
}