package com.ecommercesite.coursework.infrastructure.gateway.order;

import com.ecommercesite.coursework.entities.customer.CustomerId;
import com.ecommercesite.coursework.entities.order.Order;
import com.ecommercesite.coursework.entities.order.OrderId;
import com.ecommercesite.coursework.entities.product.Product;
import com.ecommercesite.coursework.infrastructure.gateway.product.ProductSchema;
import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;


@Entity
@Table(name = "orders")
public class OrderSchema {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(nullable = false)
  private Long customerId;

  @OneToMany(mappedBy = "order", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
  private List<OrderItemSchema> items = new ArrayList<>();

  @Column(nullable = false)
  private Double totalPrice;

  @Column(nullable = false)
  private String transactionId;

  @Column(nullable = false)
  private LocalDateTime createdAt;

  protected OrderSchema() {
    this.createdAt = LocalDateTime.now();
  }

  public OrderSchema(Order order) {
    this.customerId = order.getCustomerId().asLong();
    this.totalPrice = order.getTotalPrice();
    this.transactionId = order.getTransactionId();
    this.createdAt = LocalDateTime.now();
  }

  // Manual getter and setter methods replacing @Getter and @Setter
  public Long getId() {
    return id;
  }

  public void setId(Long id) {
    this.id = id;
  }

  public Long getCustomerId() {
    return customerId;
  }

  public void setCustomerId(Long customerId) {
    this.customerId = customerId;
  }

  public List<OrderItemSchema> getItems() {
    return items;
  }

  public void setItems(List<OrderItemSchema> items) {
    this.items = items;
  }

  public Double getTotalPrice() {
    return totalPrice;
  }

  public void setTotalPrice(Double totalPrice) {
    this.totalPrice = totalPrice;
  }

  public String getTransactionId() {
    return transactionId;
  }

  public void setTransactionId(String transactionId) {
    this.transactionId = transactionId;
  }

  public LocalDateTime getCreatedAt() {
    return createdAt;
  }

  public void setCreatedAt(LocalDateTime createdAt) {
    this.createdAt = createdAt;
  }

  // FIXED: This method was missing the items parameter in constructor
  public static Order toOrder(OrderSchema schema) {
    try {
      OrderId orderId = new OrderId(schema.getId());
      CustomerId customerId = new CustomerId(schema.getCustomerId());

      // FIXED: Properly convert order items to products list
      List<Product> products = new ArrayList<>();

      System.out.println("Converting OrderSchema with " + schema.getItems().size() + " item types");

      for (OrderItemSchema itemSchema : schema.getItems()) {
        Product product = ProductSchema.toProduct(itemSchema.getProduct());
        // Add product multiple times based on quantity
        for (int i = 0; i < itemSchema.getQuantity(); i++) {
          products.add(product);
        }
        System.out.println(
                "Added " + itemSchema.getQuantity() + " x " + product.getName().asString());
      }

      System.out.println("Total products in order: " + products.size());

      return new Order(
              orderId, customerId, products, schema.getTotalPrice(), schema.getTransactionId());
    } catch (Exception e) {
      System.err.println("Error converting OrderSchema to Order: " + e.getMessage());
      e.printStackTrace();
      throw new RuntimeException("Failed to convert OrderSchema to Order", e);
    }
  }
}