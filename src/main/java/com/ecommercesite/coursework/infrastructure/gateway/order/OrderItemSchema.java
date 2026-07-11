package com.ecommercesite.coursework.infrastructure.gateway.order;

import com.ecommercesite.coursework.infrastructure.gateway.product.ProductSchema;
import jakarta.persistence.*;
import java.time.LocalDateTime;


@Entity
@Table(name = "order_items")
public class OrderItemSchema {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "order_id", nullable = false)
  private OrderSchema order;

  @ManyToOne(fetch = FetchType.EAGER)
  @JoinColumn(name = "product_id", nullable = false)
  private ProductSchema product;

  @Column(nullable = false)
  private Integer quantity;

  @Column(nullable = false)
  private LocalDateTime createdAt;

  protected OrderItemSchema() {
    this.createdAt = LocalDateTime.now();
  }

  public OrderItemSchema(OrderSchema order, ProductSchema product, Integer quantity) {
    this.order = order;
    this.product = product;
    this.quantity = quantity;
    this.createdAt = LocalDateTime.now();
  }

  // Manual getter and setter methods replacing @Getter and @Setter
  public Long getId() {
    return id;
  }

  public void setId(Long id) {
    this.id = id;
  }

  public OrderSchema getOrder() {
    return order;
  }

  public void setOrder(OrderSchema order) {
    this.order = order;
  }

  public ProductSchema getProduct() {
    return product;
  }

  public void setProduct(ProductSchema product) {
    this.product = product;
  }

  public Integer getQuantity() {
    return quantity;
  }

  public void setQuantity(Integer quantity) {
    this.quantity = quantity;
  }

  public LocalDateTime getCreatedAt() {
    return createdAt;
  }

  public void setCreatedAt(LocalDateTime createdAt) {
    this.createdAt = createdAt;
  }
}