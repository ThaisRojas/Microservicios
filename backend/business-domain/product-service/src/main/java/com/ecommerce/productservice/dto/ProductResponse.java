package com.ecommerce.productservice.dto;

import java.math.BigDecimal;

public record ProductResponse(
    Long id, String name, BigDecimal price, Integer stock, String categoryName
) {}