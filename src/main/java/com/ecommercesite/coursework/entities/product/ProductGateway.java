package com.ecommercesite.coursework.entities.product;

import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface ProductGateway {
  Product create(Product product);

  Optional<Product> findById(Long id);

  boolean checkName(ProductName name);


    List<Product> searchByName(String nameFragment);

    Page<Product> findAll(Pageable pageable);
}
