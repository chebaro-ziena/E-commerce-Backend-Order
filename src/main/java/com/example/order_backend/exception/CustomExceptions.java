package com.example.order_backend.exception;

public class CustomExceptions {

    public static class UserNotFoundException extends RuntimeException {
        public UserNotFoundException(Long userId) {
            super("User with id " + userId + " not found");
        }
    }

    public static class CartNotFoundException extends RuntimeException {
        public CartNotFoundException(Long userId) {
            super("Cart for user id " + userId + " not found or empty");
        }
    }

    public static class OrderProcessingException extends RuntimeException {
        public OrderProcessingException(String message) {
            super(message);
        }
    }
}