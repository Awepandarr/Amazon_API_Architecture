package com.ecommercesite.coursework.entities.order;

import com.ecommercesite.coursework.entities.customer.CustomerId;
import java.util.List;
import java.util.Optional;

public interface OrderGateway {
  Order createOrder(Order order);

  Optional<Order> findById(Long orderId); // FIXED: Changed from getOrder

  List<Order> findAll(); // FIXED: Changed from getAllOrders

  List<Order> findByCustomerId(CustomerId customerId);

  boolean existsById(Long orderId);
}
