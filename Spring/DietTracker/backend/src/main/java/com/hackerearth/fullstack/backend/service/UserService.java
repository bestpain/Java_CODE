package com.hackerearth.fullstack.backend.service;

import com.hackerearth.fullstack.backend.model.User;
import com.hackerearth.fullstack.backend.repository.UserRepository;
import com.hackerearth.fullstack.backend.security.services.UserDetailsImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public long getCurrentUserId() {
        UserDetailsImpl principal = (UserDetailsImpl) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        return principal.getId();
    }

    public User getCurrentUser() {
        Long id = this.getCurrentUserId();
        return userRepository.getOne(id);
    }
}
