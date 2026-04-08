package com.restaurant.bai5;


import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class OrderRepositoryBai5 {

    private Map<Long, OrderBai5> database = new HashMap<>();
    private Long currentId = 1L;

    public OrderBai5 save(OrderBai5 order) {
        order.setId(currentId++);
        database.put(order.getId(), order);
        return order;
    }

    public Optional<OrderBai5> findById(Long id) {
        return Optional.ofNullable(database.get(id));
    }

    public boolean delete(Long id) {
        return database.remove(id) != null;
    }
}
