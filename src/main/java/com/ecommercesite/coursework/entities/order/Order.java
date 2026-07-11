package com.ecommercesite.coursework.entities.order;

import com.ecommercesite.coursework.entities.customer.CustomerId;
import com.ecommercesite.coursework.entities.product.Product;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Order {
  private final OrderId orderId;
  private final CustomerId customerId;
  private final double totalPrice;
  private final String transactionId;
  private final LocalDateTime createdAt;
  private final List<Product> items;

  public static final Order NONE = new Order();

  private Order() {
    this.orderId = OrderId.NONE;
    this.customerId = CustomerId.NONE;
    this.items = Collections.emptyList();
    this.totalPrice = 0.0;
    this.transactionId = "";
    this.createdAt = LocalDateTime.now();
  }

  public Order(
          OrderId orderId,
          CustomerId customerId,
          double totalPrice,
          String transactionId,
          LocalDateTime createdAt) {
    this.orderId = orderId;
    this.customerId = customerId;
    this.items = Collections.emptyList(); // This is why items were empty!
    this.totalPrice = totalPrice;
    this.transactionId = transactionId;
    this.createdAt = createdAt;
  }

  public Order(
          CustomerId customerId, List<Product> items, double totalPrice, String transactionId) {
    this.orderId = OrderId.NONE;
    this.customerId = customerId;
    this.items = new ArrayList<>(items);
    this.totalPrice = totalPrice;
    this.transactionId = transactionId;
    this.createdAt = LocalDateTime.now();
  }

  public Order(
          OrderId orderId,
          CustomerId customerId,
          List<Product> items,
          double totalPrice,
          String transactionId) {
    this.orderId = orderId;
    this.customerId = customerId;
    this.items = new ArrayList<>(items);
    this.totalPrice = totalPrice;
    this.transactionId = transactionId;
    this.createdAt = LocalDateTime.now();
  }

  // Getter methods
  public OrderId getOrderId() {
    return this.orderId;
  }

  public CustomerId getCustomerId() {
    return this.customerId;
  }

  public double getTotalPrice() {
    return this.totalPrice;
  }

  public String getTransactionId() {
    return this.transactionId;
  }

  public LocalDateTime getCreatedAt() {
    return this.createdAt;
  }

  public List<Product> getItems() {
    return this.items;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    Order order = (Order) o;
    return orderId.equals(order.orderId);
  }

  @Override
  public int hashCode() {
    return orderId.hashCode();
  }

  @Override
  public String toString() {
    return String.format(
            "Order{id=%s, customerId=%s, itemCount=%d, totalPrice=%.2f, transactionId='%s'}",
            orderId, customerId, items.size(), getTotalPrice(), transactionId);
  }
}