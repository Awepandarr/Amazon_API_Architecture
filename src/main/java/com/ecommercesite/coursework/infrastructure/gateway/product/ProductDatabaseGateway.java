package com.ecommercesite.coursework.infrastructure.gateway.product;

import com.ecommercesite.coursework.entities.product.Product;
import com.ecommercesite.coursework.entities.product.ProductGateway;
import com.ecommercesite.coursework.entities.product.ProductName;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

@Component
public class ProductDatabaseGateway implements ProductGateway {
  private final ProductRepository productRepository;

  public ProductDatabaseGateway(ProductRepository productRepository) {
    this.productRepository = productRepository;
  }

  @Override
  public Product create(Product product) {
    return ProductSchema.toProduct(this.productRepository.save(new ProductSchema(product)));
  }

  @Override
  public Optional<Product> findById(Long id) {
    return productRepository.findById(id).map(ProductSchema::toProduct);
  }

  @Override
  public boolean checkName(ProductName name) {
    return productRepository.findByName(name.asString()).isPresent();
  }

  @Override
  public List<Product> searchByName(String nameFragment) {
    return productRepository.findByName(nameFragment).stream()
        .map(ProductSchema::toProduct)
        .collect(Collectors.toList());
  }

  @Override
  public Page<Product> findAll(Pageable pageable) {
    return productRepository.findAll(pageable).map(ProductSchema::toProduct);
  }
}
