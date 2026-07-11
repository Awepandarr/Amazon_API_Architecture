package com.ecommercesite.coursework.infrastructure.gateway.product;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<ProductSchema, Long> {
  Optional<ProductSchema> findByName(String name);
}
