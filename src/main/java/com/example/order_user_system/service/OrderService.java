package com.example.order_user_system.service;

import com.example.order_user_system.entity.Order;

import java.util.List;

public interface OrderService {

    Order placeOrder(Order order);

    List<Order> getOrdersByUser(Long userId);

    Order updateStatus(Long orderId, String status);
}