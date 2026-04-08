package com.restaurant.bai3.service;

import com.restaurant.bai1.service.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class OrderServiceBai3 {
    private final OrderRepository orderRepository;

    @Autowired
    public OrderServiceBai3(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }
    public String getAllOrders() {
        return orderRepository.getAllOrders();
    }
    public String getOrderById(Long id) {
        return orderRepository.getOrderById(id);
    }
}
