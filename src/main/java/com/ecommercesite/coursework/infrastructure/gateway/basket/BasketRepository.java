package com.ecommercesite.coursework.infrastructure.gateway.basket;

import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface BasketRepository extends JpaRepository<BasketSchema, Long> {
  List<BasketSchema> findByCustomerId(long customerId);

  @Query("SELECT b FROM BasketSchema b WHERE b.customerId = :customerId ORDER BY b.id DESC")
  Optional<BasketSchema> findMostRecentByCustomerId(@Param("customerId") long customerId);

  long countByCustomerId(long customerId);

  Page<BasketSchema> findByCustomerId(long customerId, Pageable pageable);
}
