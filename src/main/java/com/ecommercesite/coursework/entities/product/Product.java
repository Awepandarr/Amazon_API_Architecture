package com.ecommercesite.coursework.entities.product;

public class Product {

  private final ProductId id;
  private ProductName name;
  private ProductPrice price;

  public Product(ProductName name, ProductPrice price) {
    this.id = ProductId.NONE;
    this.name = name;
    this.price = price;
  }

  public Product(ProductId id, ProductName name, ProductPrice price) {
    this.id = id;
    this.name = name;
    this.price = price;
  }

  // Getter methods
  public ProductId getId() {
    return this.id;
  }

  public ProductName getName() {
    return this.name;
  }

  public ProductPrice getPrice() {
    return this.price;
  }

  // Setter methods
  public void setName(ProductName name) {
    this.name = name;
  }

  public void setPrice(ProductPrice price) {
    this.price = price;
  }

  @Override
  public String toString() {
    return String.format("%s %s %s", Product.class.getSimpleName(), id, name);
  }
}