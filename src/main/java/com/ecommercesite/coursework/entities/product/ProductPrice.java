package com.ecommercesite.coursework.entities.product;

import com.ecommercesite.coursework.entities.product.exceptions.InvalidPriceException;

public class ProductPrice {
  private double price;
  static final ProductPrice NONE = new ProductPrice();

  private ProductPrice() {
    this.price = 0;
  }

  public ProductPrice(double price) throws InvalidPriceException {
    if (price < 0) {
      throw new InvalidPriceException("Price cannot be negative");
    }
    this.price = price;
  }

  public double asDouble() {
    return price;
  }

  public String asString() {
    return Double.toString(price);
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    ProductPrice that = (ProductPrice) o;
    return Math.abs(price - that.price) < 0.0001;
  }

  @Override
  public int hashCode() {
    return Double.hashCode(price);
  }

  @Override
  public String toString() {
    return String.format("productPrice: %.2f", price);
  }
}
