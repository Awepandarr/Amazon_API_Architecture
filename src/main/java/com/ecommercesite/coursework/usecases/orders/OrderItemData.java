package com.ecommercesite.coursework.usecases.orders;

import com.fasterxml.jackson.annotation.JsonProperty;

public record OrderItemData(
    @JsonProperty("productId") long productId,
    @JsonProperty("productName") String productName,
    @JsonProperty("productPrice") double productPrice,
    @JsonProperty("quantity") int quantity) {}
