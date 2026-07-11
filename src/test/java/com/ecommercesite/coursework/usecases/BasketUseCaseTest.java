package com.ecommercesite.coursework.usecases;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import com.ecommercesite.coursework.entities.basket.Basket;
import com.ecommercesite.coursework.entities.basket.BasketGateway;
import com.ecommercesite.coursework.entities.basket.BasketId;
import com.ecommercesite.coursework.entities.customer.CustomerGateway;
import com.ecommercesite.coursework.entities.customer.CustomerId;
import com.ecommercesite.coursework.entities.product.ProductGateway;
import com.ecommercesite.coursework.usecases.basket.BasketPublicData;
import com.ecommercesite.coursework.usecases.basket.CreateBasketUseCase;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

class CreateBasketUseCaseTest {

  @Mock private BasketGateway basketGateway;

  @Mock private CustomerGateway customerGateway;

  @Mock private ProductGateway productGateway;

  private CreateBasketUseCase createBasketUseCase;

  @BeforeEach
  void setUp() {
    MockitoAnnotations.openMocks(this);
    createBasketUseCase = new CreateBasketUseCase(basketGateway, customerGateway, productGateway);
  }

  @Test
  void shouldCreateBasketForValidCustomer() throws Exception {
    // Arrange
    long customerId = 1234L;
    CustomerId customerIdObj = new CustomerId(customerId);

    // Mock customer exists
    when(customerGateway.existById(customerIdObj)).thenReturn(true);

    // Mock basket creation
    Basket expectedBasket = new Basket(new BasketId(1L), customerIdObj);
    when(basketGateway.createBasket(any(Basket.class))).thenReturn(expectedBasket);

    // Act
    BasketPublicData result = createBasketUseCase.createBasket(customerId);

    // Assert
    assertNotNull(result);
    assertEquals(customerId, result.customerId());
    assertTrue(result.isEmpty());
    assertEquals(0, result.itemCount());

    // Verify business rules enforced
    verify(customerGateway).existById(customerIdObj);
    verify(basketGateway).createBasket(any(Basket.class));

    System.out.println("✅ Business logic tested: Only valid customers can create baskets");
  }

  @Test
  void shouldRejectBasketCreationForInvalidCustomer() throws Exception {
    // Arrange
    long invalidCustomerId = 9999L;
    CustomerId customerIdObj = new CustomerId(invalidCustomerId);

    // Mock customer doesn't exist
    when(customerGateway.existById(customerIdObj)).thenReturn(false);

    // Act & Assert
    assertThrows(
        Exception.class,
        () -> {
          createBasketUseCase.createBasket(invalidCustomerId);
        });

    // Verify basket was never created
    verify(customerGateway).existById(customerIdObj);
    verify(basketGateway, never()).createBasket(any(Basket.class));

    System.out.println("✅ Business rule enforced: Invalid customers cannot create baskets");
  }
}
