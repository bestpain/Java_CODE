package com.microservice.user.dto.response;

import com.microservice.user.entity.User;

import java.util.List;

public class UserOrders {
    public UserResponse user;
    public List<UserOrderResponse> orders;

    public UserOrders(UserResponse user , List<UserOrderResponse> userOrderResponses){
        this.user = user;
        this.orders  = userOrderResponses;
    }
}
