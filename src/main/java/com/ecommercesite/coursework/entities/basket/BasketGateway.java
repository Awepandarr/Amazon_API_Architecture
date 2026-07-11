package com.ecommercesite.coursework.entities.basket;

import com.ecommercesite.coursework.entities.customer.CustomerId;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Pageable;
//Basket Gateway
public interface BasketGateway {
  Basket createBasket(Basket basket);


  Basket updateBasket(Basket basket);

  Optional<Basket> findById(Long basketId);

  List<Basket> findAll();

  List<Basket> findByCustomerId(CustomerId customerId);

  List<Basket> findByCustomerId(CustomerId customerId, Pageable pageable);

  void deleteById(Long id);

  void clear(Long basketId);

  // FIXED: Added missing methods that are being called
  void deleteBasket(Basket basket);

  boolean existsById(Long id);

  boolean isProductInAnyBasket(Long productId);
}