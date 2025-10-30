package com.ecommerce.orderservice.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.util.List;

public record OrderRequest(
        @NotNull Long customerId,
        @NotNull @Size(min = 1) List<LineItem> items
) {
    public record LineItem(
            @NotNull Long productId,
            @NotNull @Min(1) Integer quantity,
            @NotNull @DecimalMin("0.00") BigDecimal priceAtTimeOfOrder
    ) {}
}