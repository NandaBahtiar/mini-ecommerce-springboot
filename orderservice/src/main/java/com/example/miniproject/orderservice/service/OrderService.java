package com.example.miniproject.orderservice.service;

import com.example.miniproject.orderservice.dto.*;
import com.example.miniproject.orderservice.entity.*;
import com.example.miniproject.orderservice.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;
    @Autowired
    private RestTemplate restTemplate;

    @Value("${service.user.url}")
    private String userServiceUrl;
    @Value("${service.product.url}")
    private String productServiceUrl;

    @Transactional
    public Order createOrder(OrderRequestDto requestDto) {
        // 1. Validasi user
        try {
            restTemplate.getForObject(userServiceUrl + "/" + requestDto.getUserId(), UserDto.class);
        } catch (HttpClientErrorException.NotFound e) {
            throw new RuntimeException("User not found with id: " + requestDto.getUserId());
        }

        Order order = new Order();
        order.setUserId(requestDto.getUserId());
        order.setOrderDate(LocalDate.now());

        List<OrderItem> orderItems = new ArrayList<>();
        double totalAmount = 0.0;

        // 2. Proses setiap item dalam pesanan
        for (OrderItemRequestDto itemDto : requestDto.getItems()) {
            // Panggil product-service untuk mendapatkan detail produk
            ProductDto product;
            try {
                product = restTemplate.getForObject(productServiceUrl + "/" + itemDto.getProductId(), ProductDto.class);
                if (product == null) throw new RuntimeException("Product not found");
            } catch (HttpClientErrorException.NotFound e) {
                throw new RuntimeException("Product not found with id: " + itemDto.getProductId());
            }

            // (Opsional) Cek stok produk di sini
            if (product.getStock() < itemDto.getQuantity()) {
                throw new RuntimeException("Insufficient stock for product: " + product.getName());
            }

            OrderItem orderItem = new OrderItem();
            orderItem.setProductId(itemDto.getProductId());
            orderItem.setQuantity(itemDto.getQuantity());
            orderItem.setPrice(product.getPrice()); // Simpan harga saat ini
            orderItem.setOrder(order); // Set relasi
            orderItems.add(orderItem);

            totalAmount += (product.getPrice() * itemDto.getQuantity());
        }

        order.setItems(orderItems);
        order.setTotalAmount(totalAmount);

        // (Opsional) Panggil product-service lagi untuk mengurangi stok
        // ... logika update stok

        return orderRepository.save(order);
    }
}