package com.restaurant.bai2.service;

import com.restaurant.bai1.service.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class OrderServiceBai2 {
    private final com.restaurant.bai1.service.OrderRepository orderRepository;

    @Autowired
    public OrderServiceBai2(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }
    public String getAllOrders() {
        return orderRepository.getAllOrders();
    }
    public String getOrderById(Long id) {
        return orderRepository.getOrderById(id);
    }
}
