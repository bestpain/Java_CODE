package com.example.expensetracker.service;

import com.example.expensetracker.dto.RegisterRequest;
import com.example.expensetracker.dto.UpdateProfileRequest;
import com.example.expensetracker.entity.User;
import com.example.expensetracker.exception.DuplicateEmailException;
import com.example.expensetracker.exception.NotFoundException;
import com.example.expensetracker.repository.UserRepository;
import com.example.expensetracker.security.JwtUtil;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder, JwtUtil jwtUtil) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }

    public User register(RegisterRequest r) {
        if (userRepository.existsByEmailIgnoreCase(r.getEmail())) throw new DuplicateEmailException(r.getEmail());
        String hash = passwordEncoder.encode(r.getPassword());
        User u = User.of(r.getName(), r.getEmail().toLowerCase(), hash, r.getIncomeLimit());
        return userRepository.save(u);
    }

    public String login(String email, String rawPassword) {
        User user = userRepository.findByEmailIgnoreCase(email).orElseThrow(() -> new NotFoundException("User not found"));
        if (!passwordEncoder.matches(rawPassword, user.getPasswordHash())) throw new NotFoundException("Invalid credentials");
        return jwtUtil.generateToken(user.getId());
    }

    public User getById(String id) {
        return userRepository.findById(id).orElseThrow(() -> new NotFoundException("User not found"));
    }

    public User updateProfile(String userId, UpdateProfileRequest upd) {
        User user = getById(userId);
        if (upd.getEmail() != null && !upd.getEmail().equalsIgnoreCase(user.getEmail())) {
            if (userRepository.existsByEmailIgnoreCase(upd.getEmail())) throw new DuplicateEmailException(upd.getEmail());
            user.setEmail(upd.getEmail().toLowerCase());
        }
        if (upd.getName() != null) user.setName(upd.getName());
        if (upd.getIncomeLimit() != null) user.setIncomeLimit(upd.getIncomeLimit());
        if (upd.getPassword() != null) user.setPasswordHash(passwordEncoder.encode(upd.getPassword()));
        return userRepository.save(user);
    }
}
