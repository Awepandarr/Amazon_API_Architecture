package com.ecommercesite.coursework.usecases.basket;

import com.ecommercesite.coursework.entities.basket.Basket;
import com.ecommercesite.coursework.entities.basket.BasketGateway;
import com.ecommercesite.coursework.entities.customer.CustomerGateway;
import com.ecommercesite.coursework.entities.customer.CustomerId;
import com.ecommercesite.coursework.entities.customer.exception.InvalidCustomerIdException;
import com.ecommercesite.coursework.entities.product.ProductGateway;
import com.ecommercesite.coursework.entities.product.exceptions.InvalidIdException;
import com.ecommercesite.coursework.usecases.customer.CustomerNotFound;
import jakarta.transaction.Transactional;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.data.domain.Pageable;

public class GetBasketUseCase {
  private final BasketGateway basketGateway;
  private final CustomerGateway customerGateway;
  private final ProductGateway productGateway;

  public GetBasketUseCase(
      BasketGateway basketGateway, CustomerGateway customerGateway, ProductGateway productGateway) {
    this.basketGateway = basketGateway;
    this.customerGateway = customerGateway;
    this.productGateway = productGateway;
  }

  @Transactional
  public List<BasketPublicData> getBasketsByCustomerIdWithPagination(
      long customerId, Pageable pageable)
      throws InvalidIdException, CustomerNotFound, InvalidCustomerIdException {

    CustomerId customerIdObj = new CustomerId(customerId);

    if (!customerGateway.existById(customerIdObj)) {
      throw new CustomerNotFound(customerId);
    }

    // Use the paginated version
    List<Basket> basketList = basketGateway.findByCustomerId(customerIdObj, pageable);

    return basketList.stream().map(BasketPublicData::new).collect(Collectors.toList());
  }

  @Transactional
  public List<BasketPublicData> getBasketsByCustomerId(long customerId)
      throws InvalidIdException, CustomerNotFound, InvalidCustomerIdException {

    CustomerId customerIdObj = new CustomerId(customerId);

    // Fixed: Use correct method name
    if (!customerGateway.existById(customerIdObj)) {
      throw new CustomerNotFound(customerId);
    }

    // Fixed: Use the simple version without pagination for this method
    List<Basket> basketList = basketGateway.findByCustomerId(customerIdObj);

    return basketList.stream().map(BasketPublicData::new).collect(Collectors.toList());
  }
}
