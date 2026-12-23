package com.example.order.controller;

import com.example.order.model.Order;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.server.ResponseStatusException;
import java.time.LocalDateTime;
import java.util.*;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final RestTemplate restTemplate;
    private static final Map<Long, Order> orders = new HashMap<>();
    private static long idCounter = 1;

    @Value("${USER_SERVICE_URL}")
    private String userServiceUrl;

    @Value("${PRODUCT_SERVICE_URL}")
    private String productServiceUrl;

    public OrderController(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    @GetMapping
    public List<Order> getAllOrders() {
        return new ArrayList<>(orders.values());
    }

    @PostMapping
    public Order createOrder(@RequestBody Order order) {
        try {
            restTemplate.getForObject(userServiceUrl + "/api/users/" + order.getUserId(), Object.class);
        } catch (Exception e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "User not found or service unavailable");
        }

        try {
            restTemplate.getForObject(productServiceUrl + "/api/products/" + order.getProductId(), Object.class);
        } catch (Exception e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Product not found or service unavailable");
        }

        order.setId(idCounter++);
        order.setCreatedAt(LocalDateTime.now());
        orders.put(order.getId(), order);
        return order;
    }
}
