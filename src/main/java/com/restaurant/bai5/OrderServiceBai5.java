package com.restaurant.bai5;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class OrderServiceBai5 {
    private final OrderRepositoryBai5 repository;

    @Autowired
    public OrderServiceBai5(OrderRepositoryBai5 repository) {
        this.repository = repository;
    }

    public OrderBai5 getOrder(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy đơn hàng"));
    }

    public OrderBai5 createOrder(String name) {
        return repository.save(new OrderBai5(null, name));
    }

    public String deleteOrder(Long id) {
        boolean deleted = repository.delete(id);
        if (deleted) return "Đã xóa đơn hàng " + id;
        return "Đơn hàng không tồn tại";
    }
}
