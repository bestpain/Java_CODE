package com.example.expensetracker.controller;

import com.example.expensetracker.dto.UpdateProfileRequest;
import com.example.expensetracker.dto.UserResponse;
import com.example.expensetracker.entity.User;
import com.example.expensetracker.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/user")
public class UserController {
    private final UserService userService;
    public UserController(UserService userService) { this.userService = userService; }

    @GetMapping("/me")
    public ResponseEntity<UserResponse> me(Authentication authentication) {
        String userId = (String) authentication.getPrincipal();
        User u = userService.getById(userId);
        UserResponse r = new UserResponse();
        r.setId(u.getId()); r.setName(u.getName()); r.setEmail(u.getEmail()); r.setIncomeLimit(u.getIncomeLimit());
        return ResponseEntity.ok(r);
    }

    @PutMapping("/me")
    public ResponseEntity<UserResponse> update(@Valid @RequestBody UpdateProfileRequest upd, Authentication authentication) {
        String userId = (String) authentication.getPrincipal();
        User u = userService.updateProfile(userId, upd);
        UserResponse r = new UserResponse();
        r.setId(u.getId()); r.setName(u.getName()); r.setEmail(u.getEmail()); r.setIncomeLimit(u.getIncomeLimit());
        return ResponseEntity.ok(r);
    }
}
