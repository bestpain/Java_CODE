package com.microservice.user.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.client.HttpComponentsClientHttpRequestFactory;
import org.springframework.web.client.RestClient;

import java.util.concurrent.TimeUnit;

@Configuration
public class RestClientConfig {

    @Bean
    public RestClient restClient(@Value("${order-service.base-url}") String orderServiceUrl) {

        return RestClient.builder().baseUrl(orderServiceUrl)
                .build();
    }
}