package com.example.order_backend.dto;

public class OrderResponseDto {
    private Long orderId;
    private Double total;

    public OrderResponseDto() {}

    public OrderResponseDto(Long orderId, Double total) {
        this.orderId = orderId;
        this.total = total;
    }

    public Long getOrderId() { return orderId; }
    public void setOrderId(Long orderId) { this.orderId = orderId; }

    public Double getTotal() { return total; }
    public void setTotal(Double total) { this.total = total; }
}