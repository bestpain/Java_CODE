package com.microservice.user.dto.response;

import com.microservice.user.entity.User;

import java.util.ArrayList;
import java.util.List;

public record UserResponse(long userId, String userName) {

    public static UserResponse from(User user) {
        return new UserResponse(user.getId(), user.getName());
    }

    public static List<UserResponse> from(List<User> users) {
        List<UserResponse> userResponses = new ArrayList<>();
        for(User user1: users){
            userResponses.add(new UserResponse(user1.getId(), user1.getName()));
        }
        return userResponses;
    }
}
