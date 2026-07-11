package com.ecommercesite.coursework.usecases.product;

import com.ecommercesite.coursework.entities.product.Product;
import com.fasterxml.jackson.annotation.JsonProperty;

public record ProductPublicData(
    @JsonProperty("productId") String id,
    @JsonProperty("productName") String name,
    @JsonProperty("productPrice") Double price) {
  public ProductPublicData(Product product) {
    this(product.getId().asString(), product.getName().asString(), product.getPrice().asDouble());
  }

  public ProductPublicData(String id, String name, Double price) {
    this.id = id;
    this.name = name;
    this.price = price;
  }
}
