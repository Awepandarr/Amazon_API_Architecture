package com.ecommercesite.coursework.usecases.product;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record ProductUpdateData(
    @NotBlank(message = "Product name is required")
        @Size(min = 1, max = 20, message = "Product name must be 1-20 characters")
        String name,
    @DecimalMin(value = "0.01", message = "Price must be positive") double price) {}
