package com.example.order_backend.dto;

import com.example.order_backend.dto.CartItemDto;
import java.util.List;

public class CartDto {
    private List<CartItemDto> items;

    public CartDto() {
    }

    public CartDto(List<CartItemDto> items) {
        this.items = items;
    }

    public List<CartItemDto> getItems() {
        return items;
    }

    public void setItems(List<CartItemDto> items) {
        this.items = items;
    }

    public boolean isEmpty() {
        return items == null || items.isEmpty();
    }
}