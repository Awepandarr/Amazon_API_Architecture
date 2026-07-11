package com.ecommercesite.coursework.usecases.orders;

import com.ecommercesite.coursework.entities.order.Order;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

public record OrderPublicData(
    @JsonProperty("orderId") long orderId,
    @JsonProperty("customerId") long customerId,
    @JsonProperty("items") List<OrderItemData> items,
    @JsonProperty("totalPrice") double totalPrice,
    @JsonProperty("transactionId") String transactionId,
    @JsonProperty("createdAt") LocalDateTime createdAt) {
  public OrderPublicData(Order order) {
    this(
        order.getOrderId().asLong(),
        order.getCustomerId().asLong(),
        // Group products by ID and sum quantities
        order.getItems().stream()
            .collect(
                Collectors.groupingBy(product -> product.getId().asLong(), Collectors.counting()))
            .entrySet()
            .stream()
            .map(
                entry -> {
                  var product =
                      order.getItems().stream()
                          .filter(p -> p.getId().asLong() == entry.getKey())
                          .findFirst()
                          .orElseThrow(() -> new RuntimeException("Product not found"));

                  return new OrderItemData(
                      product.getId().asLong(),
                      product.getName().asString(),
                      product.getPrice().asDouble(),
                      entry.getValue().intValue());
                })
            .collect(Collectors.toList()),
        Math.round(order.getTotalPrice() * 100.0) / 100.0,
        order.getTransactionId(),
        order.getCreatedAt());
  }
}
