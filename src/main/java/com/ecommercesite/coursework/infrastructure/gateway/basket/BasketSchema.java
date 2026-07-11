package com.ecommercesite.coursework.infrastructure.gateway.basket;

import com.ecommercesite.coursework.entities.basket.Basket;
import com.ecommercesite.coursework.entities.basket.BasketId;
import com.ecommercesite.coursework.entities.customer.CustomerId;
import com.ecommercesite.coursework.entities.product.Product;
import com.ecommercesite.coursework.entities.promotion.Promotion;
import com.ecommercesite.coursework.infrastructure.gateway.product.ProductSchema;
import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "baskets")
public class BasketSchema {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private long id;

  @Column(nullable = false)
  private long customerId;

  @OneToMany(mappedBy = "basket", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
  private List<BasketItemSchema> items = new ArrayList<>();

  @Column(length = 20)
  private String appliedPromotionCode;

  @Column(nullable = false)
  private LocalDateTime createdAt;

  @Column private LocalDateTime updatedAt;

  protected BasketSchema() {
    this.createdAt = LocalDateTime.now();
    this.updatedAt = LocalDateTime.now();
  }

  public static Basket toBasket(BasketSchema schema) {
    try {
      BasketId basketId = new BasketId(schema.getId());
      CustomerId customerId = new CustomerId(schema.getCustomerId());
      List<Product> products = new ArrayList<>();

      // Convert basket items to products (expand by quantity)
      if (schema.getItems() != null) {
        for (BasketItemSchema itemSchema : schema.getItems()) {
          Product product = ProductSchema.toProduct(itemSchema.getProduct());
          // Add the product multiple times based on quantity
          for (int i = 0; i < itemSchema.getQuantity(); i++) {
            products.add(product);
          }
        }
      }

      // Handle promotion
      Promotion promotion = mapPromotionCode(schema.getAppliedPromotionCode());

      Basket basket = new Basket(basketId, customerId, products, promotion);

      System.out.println(
          "Converted BasketSchema to Basket: "
              + basket.getItems().size()
              + " total items, "
              + schema.getItems().size()
              + " unique products");

      return basket;
    } catch (Exception e) {
      System.err.println("Error converting BasketSchema to Basket: " + e.getMessage());
      e.printStackTrace();
      throw new RuntimeException("Failed to convert basket schema", e);
    }
  }

  private static Promotion mapPromotionCode(String promotionCode) {
    if (promotionCode == null || promotionCode.trim().isEmpty()) {
      return Promotion.NONE;
    }

    switch (promotionCode.trim().toUpperCase()) {
      case "DISCOUNT10":
        return Promotion.DISCOUNT10;
      case "DISCOUNT20":
        return Promotion.DISCOUNT20;
      default:
        System.out.println("Warning: Unknown promotion code: " + promotionCode);
        return Promotion.NONE;
    }
  }

  // Getters and setters
  public long getId() {
    return id;
  }

  public void setId(long id) {
    this.id = id;
  }

  public long getCustomerId() {
    return customerId;
  }

  public void setCustomerId(long customerId) {
    this.customerId = customerId;
  }

  public List<BasketItemSchema> getItems() {
    return items;
  }

  public void setItems(List<BasketItemSchema> items) {
    this.items = items != null ? items : new ArrayList<>();
  }

  public String getAppliedPromotionCode() {
    return appliedPromotionCode;
  }

  public void setAppliedPromotionCode(String appliedPromotionCode) {
    this.appliedPromotionCode = appliedPromotionCode;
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

  @PreUpdate
  public void preUpdate() {
    this.updatedAt = LocalDateTime.now();
  }
}
