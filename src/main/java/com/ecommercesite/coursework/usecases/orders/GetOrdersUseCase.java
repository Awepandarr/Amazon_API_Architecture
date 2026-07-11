package com.ecommercesite.coursework.usecases.orders;

import com.ecommercesite.coursework.entities.customer.CustomerId;
import com.ecommercesite.coursework.entities.order.Order;
import com.ecommercesite.coursework.entities.order.OrderGateway;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;

@Service
public class GetOrdersUseCase {
  private final OrderGateway orderGateway;

  public GetOrdersUseCase(OrderGateway orderGateway) {
    this.orderGateway = orderGateway;
  }

  public List<OrderPublicData> getAllOrders() {
    List<Order> orders = orderGateway.findAll();
    return orders.stream().map(OrderPublicData::new).collect(Collectors.toList());
  }

  public List<OrderPublicData> getOrdersByCustomerId(long customerId) {
    try {
      CustomerId customerIdObj = new CustomerId(customerId);
      List<Order> orders = orderGateway.findByCustomerId(customerIdObj);
      return orders.stream().map(OrderPublicData::new).collect(Collectors.toList());
    } catch (Exception e) {
      throw new IllegalArgumentException("Invalid customer ID: " + customerId);
    }
  }

  public OrderPublicData getOrderById(long orderId) {
    Optional<Order> orderOpt = orderGateway.findById(orderId);
    if (orderOpt.isEmpty()) {
      throw new IllegalArgumentException("Order not found with ID: " + orderId);
    }
    return new OrderPublicData(orderOpt.get());
  }
}
