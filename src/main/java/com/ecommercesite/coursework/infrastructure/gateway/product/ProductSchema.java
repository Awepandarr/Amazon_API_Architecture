package com.ecommercesite.coursework.infrastructure.gateway.product;

import com.ecommercesite.coursework.entities.product.*;
import com.ecommercesite.coursework.entities.product.exceptions.InvalidIdException;
import com.ecommercesite.coursework.entities.product.exceptions.InvalidNameException;
import com.ecommercesite.coursework.entities.product.exceptions.InvalidPriceException;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.util.Objects;

@Entity
@Inheritance(strategy = InheritanceType.JOINED)
@Table(name = "Products")
public class ProductSchema {

  public static Product toProduct(ProductSchema schema) {
    try {
      return new Product(
          new ProductId(schema.getId()),
          new ProductName(schema.name),
          new ProductPrice(schema.price));
    } catch (InvalidIdException | InvalidNameException | InvalidPriceException e) {
      throw new RuntimeException(e);
    }
  }

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private long id;

  @UniqueProductName(message = "{Unique.product.name}")
  @NotBlank
  @Column(length = ProductName.MAX_LENGTH, unique = true)
  private String name;

  @NotNull @Column private double price;

  protected ProductSchema() {}

  public ProductSchema(Product product) {
    this.id = product.getId().asLong();
    this.name = product.getName().asString();
    this.price = product.getPrice().asDouble();
  }

  public String getName() {
    return this.name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public long getId() {
    return id;
  }

  public double getPrice() {
    return price;
  }

  public void setPrice(double price) {
    this.price = price;
  }

  public void setId(long id) {
    this.id = id;
  }

  @Override
  public boolean equals(Object o) {
    if (o == null || getClass() != o.getClass()) return false;
    ProductSchema that = (ProductSchema) o;
    return id == that.id
        && Objects.equals(name, that.name)
        && Double.compare(price, that.price) == 0;
  }

  @Override
  public int hashCode() {
    return Objects.hash(id, name, price);
  }
}
