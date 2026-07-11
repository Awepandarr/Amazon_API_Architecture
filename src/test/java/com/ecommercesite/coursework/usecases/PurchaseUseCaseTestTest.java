package com.ecommercesite.coursework.usecases;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import com.ecommercesite.coursework.entities.basket.Basket;
import com.ecommercesite.coursework.entities.basket.BasketGateway;
import com.ecommercesite.coursework.entities.basket.BasketId;
import com.ecommercesite.coursework.entities.customer.CustomerId;
import com.ecommercesite.coursework.entities.order.Order;
import com.ecommercesite.coursework.entities.order.OrderGateway;
import com.ecommercesite.coursework.entities.payment.*;
import com.ecommercesite.coursework.entities.product.Product;
import com.ecommercesite.coursework.entities.product.ProductId;
import com.ecommercesite.coursework.entities.product.ProductName;
import com.ecommercesite.coursework.entities.product.ProductPrice;
import com.ecommercesite.coursework.usecases.orders.OrderPublicData;
import com.ecommercesite.coursework.usecases.orders.PurchaseRequest;
import com.ecommercesite.coursework.usecases.orders.PurchaseUseCase;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

class PurchaseUseCaseTest {

  @Mock private BasketGateway basketGateway;

  @Mock private OrderGateway orderGateway;

  @Mock private PaymentGateway paymentGateway;

  private PurchaseUseCase purchaseUseCase;

  @BeforeEach
  void setUp() {
    MockitoAnnotations.openMocks(this);
    purchaseUseCase = new PurchaseUseCase(basketGateway, orderGateway, paymentGateway);
  }

  @Test
  void shouldCreateUseCaseWithMockedDependencies() {
    // This test proves we can create use case with mocks
    // No real database or infrastructure needed!
    assertNotNull(purchaseUseCase);
    assertNotNull(basketGateway);
    assertNotNull(orderGateway);
    assertNotNull(paymentGateway);
  }

  @Test
  void shouldDemonstrateTestabilityWithMocks() throws Exception {
    // Arrange - Create test data without real infrastructure
    Long basketId = 1L;
    CustomerId customerId = new CustomerId(1234L);
    BasketId basketIdObj = new BasketId(basketId);

    // Create a simple basket with one product
    ProductId productId = new ProductId(1L);
    ProductName productName = new ProductName("Test Product");
    ProductPrice productPrice = new ProductPrice(99.99);
    Product product = new Product(productId, productName, productPrice);

    Basket testBasket = new Basket(basketIdObj, customerId, List.of(product), null);

    PurchaseRequest request = new PurchaseRequest(4000056655665556L, "01/27");

    // Mock all gateway responses - no real database calls!
    when(basketGateway.findById(basketId)).thenReturn(Optional.of(testBasket));
    when(paymentGateway.processPayment(any(Payment.class)))
        .thenReturn(PaymentComplete.success("tx_test_123"));
    when(orderGateway.createOrder(any(Order.class)))
        .thenReturn(new Order(customerId, List.of(product), 99.99, "tx_test_123"));

    // Act - Execute business logic
    OrderPublicData result = purchaseUseCase.checkout(basketId, request);

    // Assert - Verify business logic worked correctly
    assertNotNull(result);
    assertEquals(1234L, result.customerId());
    assertEquals("tx_test_123", result.transactionId());

    // Verify the use case called the right methods
    verify(basketGateway, times(1)).findById(basketId);
    verify(paymentGateway, times(1)).processPayment(any(Payment.class));
    verify(orderGateway, times(1)).createOrder(any(Order.class));
    verify(basketGateway, times(1)).clear(basketId);

    System.out.println("✅ Test passed - Business logic works without infrastructure!");
  }
}
