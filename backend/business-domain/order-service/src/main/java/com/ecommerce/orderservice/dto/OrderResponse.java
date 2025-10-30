package com.ecommerce.orderservice.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public record OrderResponse(
        Long orderId,
        Long customerId,
        LocalDateTime orderDate,
        BigDecimal totalAmount,
        List<LineItem> items
) {
    public record LineItem(Long productId, Integer quantity, BigDecimal priceAtTimeOfOrder) {}
}
