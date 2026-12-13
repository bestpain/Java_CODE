package com.microservice.user.config;

import com.microservice.user.dto.response.OrderDto;
import com.microservice.user.dto.response.UserOrderResponse;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.util.Collections;
import java.util.List;
import java.util.Map;

@Component
public class OrderClient {

    private final RestClient restClient;

    public OrderClient(RestClient restClient) {
        this.restClient = restClient;
    }

    public Map<Long, List<UserOrderResponse>> getOrders(
            List<Long> ids) {

        return restClient.post()
                .uri("/api/v1/orders/user/latest")
                .body(ids)
                .retrieve()
                .body(
                        new ParameterizedTypeReference<
                                Map<Long, List<UserOrderResponse>>
                                >() {}
                );
    }
}
