package com.fpt.minishop.controllers;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fpt.minishop.entities.OrderEntity;

@RestController
public class OrderController {
    @GetMapping("/orders")
    public List<OrderEntity> getOrders() {
        List<OrderEntity> orders = new ArrayList<>();
        orders.add(new OrderEntity("1", "Product 1", 2));
        orders.add(new OrderEntity("2", "Product 2", 1));
        return orders;
    }
    @GetMapping("/orders/{orderId}")
    public List<OrderEntity>getOrderById(String orderId){
        List<OrderEntity> orders = new ArrayList<>();
        orders.add(new OrderEntity("1", "Product 1", 2));
        orders.add(new OrderEntity("2", "Product 2", 1));
        List<OrderEntity> result = new ArrayList<>();
        for(OrderEntity order: orders){
            if(order.getOrderId().equals(orderId)){
                result.add(order);
            }
        }
        return result;
    }
}
