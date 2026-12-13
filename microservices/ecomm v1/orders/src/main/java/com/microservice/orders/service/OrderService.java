package com.microservice.orders.service;

import com.microservice.orders.dto.request.CreateOrderRequest;
import com.microservice.orders.dto.response.OrderResponse;
import com.microservice.orders.entity.Order;
import com.microservice.orders.repository.OrdersRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.weaver.ast.Or;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class OrderService {
    private final OrdersRepository ordersRepository;

    public List<OrderResponse> createOrders(List<CreateOrderRequest> requests) {
        List<Order> orderResponses = requests.stream().map(request -> {
            Order order = new Order();
            order.setUserId(request.userId());
            order.setProductName(request.productName());
            order.setCreatedAt(request.createdAt());
            order.setAmount(request.amount());
            return order;
        }).toList();

        List<Order> orders = ordersRepository.saveAll(orderResponses);

        return OrderResponse.from(orders);
    }

    public List<OrderResponse> getOrders(){
        return OrderResponse.from(ordersRepository.findAll());
    }

    public List<Order> getAllOrdersForGivenUserId(Long userId){
        long start = System.nanoTime();

        List<Order> orders = ordersRepository.findByUserId(userId);

        long end = System.nanoTime();

        log.info("getAllOrdersForGivenUserId call took {} ms",
                (end - start) / 1_000_000.0);

        return orders;
    }

    public List<Order> getLatestOrderForGivenUserId(Long userId, Pageable page){
        //where userid and orderby created at desc , limit 3
        long start = System.nanoTime();

        List<Order> orders = ordersRepository.findByUserIdOrderByCreatedAtDesc(userId, page);

        long end = System.nanoTime();

        log.info("getLastThreeOrderForGivenUserId call took {} ms",
                (end - start) / 1_000_000.0);

        return orders;
    }

    public Map<Long, List<Order>> getLatestOrdersForGivenUserIdsUsingStreams(List<Long> userIds){
        //select all from orders where userids  order by created at
        long start = System.nanoTime();

        List<Order> orders = ordersRepository.findByUserIdInOrderByCreatedAtDesc(userIds);

        long end = System.nanoTime();

        log.info("getLatestOrdersForGivenUserIdsUsingStreams call took {} ms",
                (end - start) / 1_000_000.0);

        Map<Long, List<Order>> ordersByUserId =  orders.stream().collect(Collectors.groupingBy(order -> order.getUserId(),
                Collectors.collectingAndThen(Collectors.toList() , list -> list.stream().limit(3).toList())));

        return ordersByUserId;
    }

    public Map<Long,List<OrderResponse>> getLatestOrdersForGivenUserIdsUsingWindowFunction(List<Long> userIds, int limit){
        long start = System.nanoTime();

        List<Order> orders = ordersRepository.findLatestOrders(userIds, limit);

        long end = System.nanoTime();

        log.info("getLatestOrdersForGivenUserIds call took {} ms",
                (end - start) / 1_000_000.0);

        Map<Long, List<OrderResponse>> ordersByUserId = orders.stream().collect(Collectors.groupingBy(order -> order.getUserId(),
                Collectors.collectingAndThen(Collectors.toList(), userOrders ->
                        userOrders.stream().map(order -> new OrderResponse(order.getId(), order.getAmount(),
                                order.getProductName(), order.getCreatedAt(), order.getUserId())).toList())));
        return ordersByUserId;
    }
}
