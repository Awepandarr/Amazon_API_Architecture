package com.ecommercesite.coursework.usecases.promotion;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record PromotionApplied(
    @NotBlank(message = "Promotional code cannot be empty")
        @Size(min = 6, max = 20, message = "Promotional code must be between 6 characters")
        String promotionCode) {}
