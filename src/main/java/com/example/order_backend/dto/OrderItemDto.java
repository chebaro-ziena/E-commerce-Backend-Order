package com.example.order_backend.dto;

import com.example.order_backend.model.OrderItem;

public class OrderItemDto {
    private Long productId;
    private int quantity;
    private double price;

    
    public OrderItemDto(OrderItem item) {
        this.productId = item.getProductId();
        this.quantity = item.getQuantity();
        this.price = item.getPrice();
    }

 
    public OrderItemDto() {
    }

    
    public Long getProductId() {
        return productId;
    }

    public void setProductId(Long productId) {
        this.productId = productId;
    }

    
    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    
    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }
}