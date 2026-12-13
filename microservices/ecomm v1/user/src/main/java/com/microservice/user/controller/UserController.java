package com.microservice.user.controller;

import com.microservice.user.dto.response.CursorPageResponse;
import com.microservice.user.dto.response.PageResponse;
import com.microservice.user.dto.response.UserOrders;
import com.microservice.user.dto.response.UserResponse;
import com.microservice.user.dto.request.CreateUserRequest;
import com.microservice.user.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
@Validated
public class UserController {

    private final UserService userService;

    @PostMapping
    public ResponseEntity<UserResponse> createUser(
            @Valid @RequestBody CreateUserRequest request) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(userService.createUser(request));
    }

    @PostMapping("/bulk")
    public ResponseEntity<List<UserResponse>> createUsers(
            @Valid @RequestBody List<CreateUserRequest> requests) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(userService.createUsers(requests));
    }

    @GetMapping
    public ResponseEntity<PageResponse<UserResponse>> getUsers(

            @RequestParam(defaultValue = "0") int page,

            @RequestParam(defaultValue = "10") int size) {

        return ResponseEntity.ok(
                userService.getUsers(page, Math.min(size, 100))
        );
    }

    @GetMapping("/cursor")
    public ResponseEntity<CursorPageResponse<UserResponse>> getUsersAfter(

            @RequestParam(required = false) Long cursor,

            @RequestParam(defaultValue = "10") int limit) {

        return ResponseEntity.ok(
                userService.getUsersAfter(cursor, Math.min(limit, 100))
        );
    }

    @GetMapping("/orders/cursor")
    public ResponseEntity<CursorPageResponse<UserOrders>> getUsersAndOrders(

            @RequestParam(required = false) Long cursor,

            @RequestParam(defaultValue = "10") int limit) {

        return ResponseEntity.status(HttpStatus.OK).body(userService.getOrdersForUsers(cursor, Math.min(limit, 100)));

    }
}