package com.ecommercesite.coursework.usecases.orders;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

public record PurchaseRequest(
    @NotNull(message = "Credit card number cannot be null") Long creditCardNumber,
    @NotNull(message = "Expiry date cannot be null")
        @Pattern(
            regexp = "^(0[1-9]|1[0-2])/\\d{2}$",
            message = "Expiry date must be in MM/yy format")
        String expiryDate) {}
