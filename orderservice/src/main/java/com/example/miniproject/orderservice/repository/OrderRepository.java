package com.example.miniproject.orderservice.repository;
import com.example.miniproject.orderservice.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
public interface OrderRepository extends JpaRepository<Order, Long> {}