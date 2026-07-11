package com.ecommercesite.coursework.infrastructure.gateway.basket;

import com.ecommercesite.coursework.infrastructure.gateway.product.ProductSchema;
import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;


@Entity
@Table(name = "BasketItems")
public class BasketItemSchema {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @ManyToOne(fetch = FetchType.EAGER)
  @JoinColumn(name = "basket_id", nullable = false)
  private BasketSchema basket;

  @ManyToOne(fetch = FetchType.EAGER)
  @JoinColumn(name = "product_id", nullable = false)
  private ProductSchema product;

  @NotNull
  @Min(1)
  @Column(nullable = false)
  private int quantity;

  @Column(nullable = false)
  private LocalDateTime createdAt;

  @Column
  private LocalDateTime updatedAt;

  // Default constructor
  public BasketItemSchema() {
    this.createdAt = LocalDateTime.now();
    this.updatedAt = LocalDateTime.now();
  }

  // FIXED: Parameterized constructor now properly initializes timestamp fields
  public BasketItemSchema(BasketSchema basket, ProductSchema product, int quantity) {
    this.basket = basket;
    this.product = product;
    this.quantity = quantity;
    this.createdAt = LocalDateTime.now(); // FIXED: Initialize createdAt
    this.updatedAt = LocalDateTime.now(); // FIXED: Initialize updatedAt
  }

  @PrePersist
  protected void onCreate() {
    if (this.createdAt == null) {
      this.createdAt = LocalDateTime.now();
    }
    if (this.updatedAt == null) {
      this.updatedAt = LocalDateTime.now();
    }
  }

  // Add @PreUpdate to update the updatedAt timestamp
  @PreUpdate
  protected void onUpdate() {
    this.updatedAt = LocalDateTime.now();
  }

  // Manual getter and setter methods replacing @Setter
  public Long getId() {
    return id;
  }

  public void setId(Long id) {
    this.id = id;
  }

  public BasketSchema getBasket() {
    return basket;
  }

  public void setBasket(BasketSchema basket) {
    this.basket = basket;
  }

  public ProductSchema getProduct() {
    return product;
  }

  public void setProduct(ProductSchema product) {
    this.product = product;
  }

  public int getQuantity() {
    return quantity;
  }

  public void setQuantity(int quantity) {
    this.quantity = quantity;
  }

  public LocalDateTime getCreatedAt() {
    return createdAt;
  }

  public void setCreatedAt(LocalDateTime createdAt) {
    this.createdAt = createdAt;
  }

  public LocalDateTime getUpdatedAt() {
    return updatedAt;
  }

  public void setUpdatedAt(LocalDateTime updatedAt) {
    this.updatedAt = updatedAt;
  }
}