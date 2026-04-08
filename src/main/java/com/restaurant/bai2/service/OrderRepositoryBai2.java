package com.restaurant.bai2.service;

import org.springframework.stereotype.Repository;

@Repository
public class OrderRepositoryBai2 {
    public String getAllOrders(){
        return "Danh sach toan bo don hang";
    }
    public String getOrderById(Long id){
        return "Thong tin don hang co id: " + id;
    }
}
