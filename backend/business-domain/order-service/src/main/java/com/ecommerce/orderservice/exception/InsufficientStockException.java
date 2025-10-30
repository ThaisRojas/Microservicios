package com.ecommerce.orderservice.exception;

public class InsufficientStockException extends RuntimeException {
    public InsufficientStockException(Long productId, Integer qty) {
        super("Insufficient stock for product " + productId + " (qty: " + qty + ")");
    }
}
