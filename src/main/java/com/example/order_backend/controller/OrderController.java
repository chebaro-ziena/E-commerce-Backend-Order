package com.example.order_backend.controller;

import com.example.order_backend.dto.OrderResponseDto;
import com.example.order_backend.model.Order;
import com.example.order_backend.service.OrderService;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
@CrossOrigin(origins = "http://localhost:3000")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    /**
     * Get all orders with total price
     */
    @GetMapping("/total")
    public List<OrderResponseDto> getAllOrders() {
        return orderService.getAllOrders();
    }

    /**
     * Place order for a user
     */
    @PostMapping("/{userId}/checkout")
    public ResponseEntity<Order> placeOrder(@PathVariable Long userId) {
        return ResponseEntity.ok(orderService.placeOrder(userId));
    }

    /**
     * Get all orders for a specific user
     */
    @GetMapping("/{userId}")
    public ResponseEntity<List<Order>> getOrders(@PathVariable Long userId) {
        return ResponseEntity.ok(orderService.getOrders(userId));
    }
}
