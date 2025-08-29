package com.example.order_backend.service;

import com.example.order_backend.dto.CartDto;
import com.example.order_backend.dto.CartItemDto;
import com.example.order_backend.dto.OrderResponseDto;
import com.example.order_backend.model.Order;
import com.example.order_backend.model.OrderItem;
import com.example.order_backend.repository.OrderItemRepository;
import com.example.order_backend.repository.OrderRepository;
import com.example.order_backend.exception.CustomExceptions;

import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {

    private static final Logger logger = LoggerFactory.getLogger(OrderService.class);

    private final OrderRepository orderRepository;
    private final OrderItemRepository orderItemRepository;
    private final RestTemplate restTemplate;

    private final String CART_SERVICE_URL = "http://localhost:8082/cart/";

    /**
     * Place order for a user
     */
    public Order placeOrder(Long userId) {
    try {
        logger.info("Placing order for userId: {}", userId);

        // 1️⃣ Get cart items from Cart Service
        CartDto cart = restTemplate.getForObject(CART_SERVICE_URL + userId, CartDto.class);

        if (cart == null || cart.getItems() == null || cart.getItems().isEmpty()) {
            logger.warn("Cart is empty for userId: {}", userId);
            throw new CustomExceptions.CartNotFoundException(userId);
        }

        logger.info("Cart retrieved: {} items", cart.getItems().size());

        // 2️⃣ Create Order and OrderItems
        Order order = new Order();
        order.setUserId(userId);

        double total = 0;

        List<OrderItem> orderItems = cart.getItems().stream().map(cartItem -> {
            OrderItem orderItem = new OrderItem();
            orderItem.setOrder(order);
            orderItem.setProductId(cartItem.getProductId());
            orderItem.setQuantity(cartItem.getQuantity());

            // Safe check for price
            double price = cartItem.getPrice() != null ? cartItem.getPrice() : 0;
            orderItem.setPrice(price);

            logger.debug("OrderItem created: productId={}, quantity={}, price={}",
                    cartItem.getProductId(), cartItem.getQuantity(), price);

            return orderItem;
        }).toList();

        // Compute total
        total = orderItems.stream()
                .mapToDouble(item -> item.getPrice() * item.getQuantity())
                .sum();

        order.setItems(orderItems);
        order.setTotal(total); 

        // 3️⃣ Save Order and Items
        orderRepository.save(order);
        orderItemRepository.saveAll(orderItems);

        logger.info("Order saved with {} items for userId: {} | Total={}", 
                     orderItems.size(), userId, total);

        // 4️⃣ Clear cart in Cart Service
        restTemplate.delete(CART_SERVICE_URL + userId + "/clear");
        logger.info("Cart cleared for userId: {}", userId);

        return order;

    } catch (CustomExceptions.CartNotFoundException ex) {
        logger.error("Custom exception occurred: {}", ex.getMessage());
        throw ex;
    } catch (Exception ex) {
        logger.error("Order processing failed for userId {}: {}", userId, ex.getMessage(), ex);
        throw new CustomExceptions.OrderProcessingException(ex.getMessage());
    }
}


    /**
     * Get all orders as DTOs with total price
     */
    public List<OrderResponseDto> getAllOrders() {
        return orderRepository.findAll()
            .stream()
            .map(order -> new OrderResponseDto(order.getId(), order.getTotal()))
            .toList();
    }

    /**
     * Get all orders for a specific user
     */
    public List<Order> getOrders(Long userId) {
        return orderRepository.findByUserId(userId);
    }
}







