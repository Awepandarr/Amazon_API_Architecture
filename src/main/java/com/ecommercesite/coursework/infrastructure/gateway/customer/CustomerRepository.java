package com.ecommercesite.coursework.infrastructure.gateway.customer;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface CustomerRepository extends JpaRepository<CustomerSchema, Long> {
  boolean existsByEmail(String email);

  Optional<CustomerSchema> findByEmail(String email);

  @Query(
      "SELECT c FROM CustomerSchema c WHERE LOWER(c.firstName) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR LOWER(c.lastName) LIKE LOWER(CONCAT('%', :searchTerm, '%'))")
  List<CustomerSchema> searchByName(@Param("searchTerm") String searchTerm);

  @Query("SELECT c FROM CustomerSchema c ORDER BY c.id ASC")
  List<CustomerSchema> findAllCustomers();
}
