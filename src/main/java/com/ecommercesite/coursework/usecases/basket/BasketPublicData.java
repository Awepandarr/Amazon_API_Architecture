package com.ecommercesite.coursework.usecases.basket;

import com.ecommercesite.coursework.entities.basket.Basket;
import com.ecommercesite.coursework.entities.promotion.Promotion;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import java.util.stream.Collectors;

public record BasketPublicData(
    @JsonProperty("basketId") long basketId,
    @JsonProperty("customerId") long customerId,
    @JsonProperty("items") List<BasketItemData> items,
    @JsonProperty("isEmpty") boolean isEmpty,
    @JsonProperty("itemCount") int itemCount,
    @JsonProperty("totalPrice") double totalPrice,
    @JsonProperty("originalPrice") double originalPrice,
    @JsonProperty("discountAmount") double discountAmount,
    @JsonProperty("appliedPromotionalCode") String promotionalCode) {
  public BasketPublicData(Basket basket) {
    this(
        basket.getId().asLong(),
        basket.getCustomerId().asLong(),
        basket.getItems().stream()
            .collect(
                Collectors.groupingBy(product -> product.getId().asLong(), Collectors.counting()))
            .entrySet()
            .stream()
            .map(
                entry -> {
                  // Get the product details from any instance
                  var product =
                      basket.getItems().stream()
                          .filter(p -> p.getId().asLong() == entry.getKey())
                          .findFirst()
                          .orElseThrow(() -> new RuntimeException("Product not found in basket"));

                  return new BasketItemData(
                      product.getId().asLong(),
                      product.getName().asString(),
                      product.getPrice().asDouble(),
                      entry.getValue().intValue());
                })
            .collect(Collectors.toList()),
        basket.isEmpty(),
        basket.getItemCount(),
        Math.round(basket.getTotalPrice() * 100.0) / 100.0, // Round to 2 decimal places
        Math.round(basket.getOriginalPrice() * 100.0) / 100.0,
        Math.round(basket.getDiscountAmount() * 100.0) / 100.0,
        basket.getPromotionalCode() != null && basket.getPromotionalCode() != Promotion.NONE
            ? basket.getPromotionalCode().getPromotionalCode().asString()
            : null);
  }

  public static record BasketItemData(
      @JsonProperty("productId") long productId,
      @JsonProperty("productName") String productName,
      @JsonProperty("productPrice") double productPrice,
      @JsonProperty("quantity") int quantity) {}
}
