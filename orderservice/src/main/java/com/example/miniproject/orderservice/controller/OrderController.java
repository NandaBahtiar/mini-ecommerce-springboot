package com.example.miniproject.orderservice.controller;

import com.example.miniproject.orderservice.dto.OrderRequestDto;
import com.example.miniproject.orderservice.entity.Order;
import com.example.miniproject.orderservice.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/orders")
public class OrderController {
    @Autowired
    private OrderService orderService;

    @PostMapping
    public ResponseEntity<Order> createOrder(@RequestBody OrderRequestDto requestDto) {
        Order newOrder = orderService.createOrder(requestDto);
        return new ResponseEntity<>(newOrder, HttpStatus.CREATED);
    }
}