package com.example.order_user_system.service;

import com.example.order_user_system.entity.User;

public interface UserService {

    User register(User user);

    User login(String email, String password);
}