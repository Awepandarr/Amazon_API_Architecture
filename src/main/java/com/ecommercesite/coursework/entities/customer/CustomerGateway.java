package com.ecommercesite.coursework.entities.customer;

import jakarta.transaction.Transactional;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface CustomerGateway {
  Customer createCustomer(Customer customer);

  Optional<Customer> findById(CustomerId customerId);

  boolean existsById(CustomerId customerId);

  boolean existsByEmail(String email);

  boolean existById(CustomerId id);

  @Transactional
  Optional<Customer> findByEmail(CustomerEmail email);

  @Transactional
  List<Customer> findAll();

  @Transactional
  Page<Customer> findAll(Pageable pageable);

  @Transactional
  void deleteById(CustomerId id);
}
