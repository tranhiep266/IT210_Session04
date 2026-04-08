package com.restaurant.bai5;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;


@Controller
@RequestMapping("/bai5/orders")
public class OrderControllerBai5 {

    private final OrderServiceBai5 service;

    @Autowired
    public OrderControllerBai5(OrderServiceBai5 service) {
        this.service = service;
    }
    @GetMapping("/{id}")
    @ResponseBody
    public Object getOrder(@PathVariable String id) {
        try {
            Long orderId = Long.parseLong(id);
            return service.getOrder(orderId);
        } catch (NumberFormatException e) {
            return "ID đơn hàng phải là một số";
        }
    }
    @PostMapping
    @ResponseBody
    public Object createOrder(@RequestParam("name") String name) {
        return service.createOrder(name);
    }
    @DeleteMapping("/{id}")
    @ResponseBody
    public String deleteOrder(@PathVariable Long id) {
        return service.deleteOrder(id);
    }
}