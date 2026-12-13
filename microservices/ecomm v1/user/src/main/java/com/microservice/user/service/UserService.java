package com.microservice.user.service;

import com.microservice.user.config.OrderClient;
import com.microservice.user.dto.response.*;
import com.microservice.user.entity.User;
import com.microservice.user.dto.request.CreateUserRequest;
import com.microservice.user.repository.UserRepository;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import jakarta.transaction.Transactional;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final OrderClient orderClient;

    public UserResponse createUser(CreateUserRequest request) {

        User user = new User();
        user.setName(request.name());

        return UserResponse.from(userRepository.save(user));

    }

    @Transactional
    public List<UserResponse> createUsers(List<CreateUserRequest> requests) {

        List<User> users = requests.stream()
                .map(request -> {
                    User user = new User();
                    user.setName(request.name());
                    return user;
                })
                .toList();

        return UserResponse.from(userRepository.saveAll(users));
    }

    public PageResponse<UserResponse> getUsers(int page, int size) {

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("id").ascending()
        );

        Page<User> result = userRepository.findAll(pageable);

        return new PageResponse<>(
                UserResponse.from(result.getContent()),
                result.getTotalElements(),
                result.getTotalPages(),
                result.getNumber(),
                result.getSize(),
                result.isFirst(),
                result.isLast()
        );
    }


    public CursorPageResponse<UserResponse> getUsersAfter(
            Long cursor,
            int limit) {

        long lastId = cursor == null ? 0 : cursor;

        Pageable pageable = PageRequest.of(0, limit);

        List<User> users = userRepository.findByIdGreaterThanOrderByIdAsc(
                lastId,
                pageable
        );

        Long nextCursor = users.isEmpty()
                ? null
                : users.get(users.size() - 1).getId();

        return new CursorPageResponse<>(
                UserResponse.from(users),
                nextCursor,
                users.size() == limit
        );
    }

    @CircuitBreaker(
            name = "orderService",
            fallbackMethod = "orderFallback"
    )
    public Map<Long, List<UserOrderResponse>> getOrders(List<Long> userIds) {
        return orderClient.getOrders(userIds);
    }

    public Map<Long, List<UserOrderResponse>> orderFallback(
            List<Long> userIds,
            Exception ex) {

        System.out.println("Order service unavailable: " + ex.getMessage());

        return Map.of();
    }

    public CursorPageResponse<UserOrders> getOrdersForUsers(Long cursor, int limit) {
        long lastId = cursor == null ? 0 : cursor;
        Pageable pageable = PageRequest.of(0, limit);
        List<User> users = userRepository.findByIdGreaterThanOrderByIdAsc(
                lastId,
                pageable
        );

        if (users.isEmpty()) {
            return new CursorPageResponse<>(
                    List.of(),
                    null,
                    false
            );
        }

        List<Long> userIds = users.stream().map(user -> user.getId()).toList();

        Long nextCursor = users.isEmpty() ? null : users.get(userIds.size() - 1).getId();

        Map<Long, List<UserOrderResponse>> ordersByUsers = getOrders(userIds);

        List<UserOrders> userOrdersList = users.stream().map(user -> new UserOrders(UserResponse.from(user),
                ordersByUsers.getOrDefault(user.getId(), List.of()))).toList();

        return new CursorPageResponse<>(userOrdersList, nextCursor, users.size() == limit);
    }
}
