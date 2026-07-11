package com.ecommercesite.coursework.infrastructure.gateway.order;

import com.ecommercesite.coursework.entities.customer.CustomerId;
import com.ecommercesite.coursework.entities.order.Order;
import com.ecommercesite.coursework.entities.order.OrderGateway;
import com.ecommercesite.coursework.infrastructure.gateway.product.ProductRepository;
import com.ecommercesite.coursework.infrastructure.gateway.product.ProductSchema;
import jakarta.transaction.Transactional;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;
import org.springframework.stereotype.Component;

@Component
public class OrderDatabaseGateway implements OrderGateway {
  private final OrderRepository orderRepository;
  private final ProductRepository productRepository;

  public OrderDatabaseGateway(
      OrderRepository orderRepository, ProductRepository productRepository) {
    this.orderRepository = orderRepository;
    this.productRepository = productRepository;
  }

  @Override
  @Transactional
  public Order createOrder(Order order) {

    OrderSchema schema = new OrderSchema(order);
    schema = orderRepository.save(schema);

    // Group products by ID and count quantities
    Map<Long, Integer> productQuantities =
        order.getItems().stream()
            .collect(
                Collectors.groupingBy(
                    product -> product.getId().asLong(),
                    Collectors.collectingAndThen(Collectors.counting(), Long::intValue)));

    for (Map.Entry<Long, Integer> entry : productQuantities.entrySet()) {
      ProductSchema productSchema =
          productRepository
              .findById(entry.getKey())
              .orElseThrow(() -> new RuntimeException("Product not found: " + entry.getKey()));

      OrderItemSchema item = new OrderItemSchema(schema, productSchema, entry.getValue());
      schema.getItems().add(item);

      System.out.println(
          "➕ Added order item: " + productSchema.getName() + " x" + entry.getValue());
    }

    schema = orderRepository.save(schema);

    Order savedOrder = OrderSchema.toOrder(schema);

    return savedOrder;
  }

  @Override
  public Optional<Order> findById(Long orderId) {
    return orderRepository
        .findById(orderId)
        .map(
            schema -> {
              return OrderSchema.toOrder(schema);
            });
  }

  @Override
  public List<Order> findAll() {
    return orderRepository.findAll().stream()
        .map(OrderSchema::toOrder)
        .collect(Collectors.toList());
  }

  @Override
  public List<Order> findByCustomerId(CustomerId customerId) {
    return orderRepository.findByCustomerIdOrderByCreatedAtDesc(customerId.asLong()).stream()
        .map(OrderSchema::toOrder)
        .collect(Collectors.toList());
  }

  @Override
  public boolean existsById(Long id) {
    return orderRepository.existsById(id);
  }
}
