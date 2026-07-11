package com.ecommercesite.coursework.entities.basket;

import com.ecommercesite.coursework.entities.customer.CustomerId;
import com.ecommercesite.coursework.entities.product.Product;
import com.ecommercesite.coursework.entities.promotion.Promotion;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
//basket
public class Basket {
  private final BasketId id;
  private final CustomerId customerId;
  private final List<Product> items;
  private Promotion promotion;
  public static final Basket NONE = new Basket();

  private Basket() {
    this.id = BasketId.NONE;
    this.customerId = CustomerId.NONE;
    this.items = Collections.emptyList();
    this.promotion = Promotion.NONE;
  }

  public Basket(BasketId id, CustomerId customerId) {
    this.id = id;
    this.customerId = customerId;
    this.items = new ArrayList<>();
    this.promotion = Promotion.NONE;
  }

  public Basket(BasketId id, CustomerId customerId, List<Product> items, Promotion promotion) {
    this.id = id;
    this.customerId = customerId;
    this.items = new ArrayList<>(items);
    this.promotion = promotion != null ? promotion : Promotion.NONE;
  }


  public BasketId getId() {
    return id;
  }

  public CustomerId getCustomerId() {
    return customerId;
  }

  public List<Product> getItems() {
    return Collections.unmodifiableList(items);
  }

  public Promotion getPromotionalCode() {
    return promotion != null ? promotion : Promotion.NONE;
  }

  public void applyPromotion(Promotion promotion) {
    this.promotion = promotion != null ? promotion : Promotion.NONE;
  }

  public void addItem(Product product) {
    if (product != null) {
      items.add(product);
    }
  }

  public void removeItem(Product product) {
    items.remove(product);
  }

  public boolean isEmpty() {
    return items.isEmpty();
  }

  public int getItemCount() {
    return items.size();
  }

  public double getTotalPrice() {
    double originalPrice = getOriginalPrice();

    if (promotion != null && promotion != Promotion.NONE) {
      double discount = promotion.calculateDiscount(originalPrice);
      return Math.max(0.0, originalPrice - discount);
    }

    return originalPrice;
  }

  public double getOriginalPrice() {
    return items.stream()
            .filter(Objects::nonNull)
            .mapToDouble(product -> product.getPrice().asDouble())
            .sum();
  }

  public double getDiscountAmount() {
    if (promotion == null || promotion == Promotion.NONE) {
      return 0.0;
    }
    return promotion.calculateDiscount(getOriginalPrice());
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    Basket basket = (Basket) o;
    return id.equals(basket.id);
  }

  @Override
  public int hashCode() {
    return Objects.hash(id);
  }

  @Override
  public String toString() {
    return String.format(
            "Basket{id=%s, customerId=%s, itemCount=%d, promotion=%s}",
            id, customerId, items.size(), promotion != null ? promotion.toString() : "NONE");
  }
}