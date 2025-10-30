package com.ecommerce.productservice.dto;

import java.math.BigDecimal;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record ProductRequest(
    @NotBlank String name,
    @NotNull @DecimalMin(value = "0.00") BigDecimal price,
    @NotNull @Min(0) Integer stock,
    @NotBlank String categoryName
) {}
