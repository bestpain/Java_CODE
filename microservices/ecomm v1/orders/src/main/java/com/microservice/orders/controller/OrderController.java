package com.microservice.orders.controller;

import com.microservice.orders.dto.request.CreateOrderRequest;
import com.microservice.orders.dto.response.OrderResponse;
import com.microservice.orders.entity.Order;
import com.microservice.orders.service.OrderService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/orders")
public class OrderController {
    private final OrderService orderService;

    @PostMapping("/bulk")
    public ResponseEntity<List<OrderResponse>> createOrders(
            @Valid @RequestBody List<CreateOrderRequest> requests) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(orderService.createOrders(requests));
    }

    @GetMapping
    public ResponseEntity<List<OrderResponse>> getAllOrders(){
        return ResponseEntity.status(HttpStatus.OK).body(orderService.getOrders());
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Order>> getAllOrdersForGivenUser(@PathVariable Long userId){
        return ResponseEntity.status(HttpStatus.OK).body(orderService.getAllOrdersForGivenUserId(userId));
    }

    @GetMapping("/user/{userId}/latest")
    public ResponseEntity<List<Order>> getLatestOrdersForGivenUser(@PathVariable Long userId){
        Pageable page = (Pageable) PageRequest.of(0, 3);
        return ResponseEntity.status(HttpStatus.OK).body(orderService.getLatestOrderForGivenUserId(userId, page));
    }

    @PostMapping("/user/v1/latest")
    public ResponseEntity<Map<Long, List<Order>>> getLatestOrdersForGivenUsers(@RequestBody List<Long> userIds){
//        Pageable page = (Pageable) PageRequest.of(0, 3);
        return ResponseEntity.status(HttpStatus.OK).body(orderService.getLatestOrdersForGivenUserIdsUsingStreams(userIds));
    }

    @PostMapping("/user/latest")
    public ResponseEntity<Map<Long,List<OrderResponse>>> getLatestKOrdersForGivenUsers(@RequestBody List<Long> userIds){
        return ResponseEntity.status(HttpStatus.OK).body(orderService.getLatestOrdersForGivenUserIdsUsingWindowFunction(userIds, 3));
    }


}
