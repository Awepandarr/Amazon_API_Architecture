package com.ecommercesite.coursework.infrastructure.gateway.order;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<OrderSchema, Long> {
  List<OrderSchema> findByCustomerIdOrderByCreatedAtDesc(Long customerId);
}
