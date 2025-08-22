package com.example.orderservice.controller;

import com.example.orderservice.client.UserClient;
import com.example.orderservice.model.Order;
import com.example.orderservice.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderController {
    @Autowired
    private OrderRepository orderRepository;
    @Autowired
    private UserClient userClient;

    @GetMapping
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    @PostMapping
    public ResponseEntity<Order> createOrder(@RequestBody Order order) {
        return userClient.getUser(order.getUserId())
                .map(user -> {
                    Order savedOrder = orderRepository.save(order);
                    return ResponseEntity.ok(savedOrder);
                })
                .defaultIfEmpty(ResponseEntity.badRequest().build())
                .block();
    }
}