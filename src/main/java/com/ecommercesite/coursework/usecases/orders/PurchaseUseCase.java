package com.ecommercesite.coursework.usecases.orders;

import com.ecommercesite.coursework.entities.basket.Basket;
import com.ecommercesite.coursework.entities.basket.BasketGateway;
import com.ecommercesite.coursework.entities.order.Order;
import com.ecommercesite.coursework.entities.order.OrderGateway;
import com.ecommercesite.coursework.entities.payment.*;
import com.ecommercesite.coursework.entities.payment.exception.InvalidCardNumber;
import com.ecommercesite.coursework.entities.payment.exception.InvalidExpiryDateException;
import jakarta.transaction.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class PurchaseUseCase {
  private static final Logger logger = LoggerFactory.getLogger(PurchaseUseCase.class);

  private final BasketGateway basketGateway;
  private final OrderGateway orderGateway;
  private final PaymentGateway paymentGateway;

  public PurchaseUseCase(
      BasketGateway basketGateway, OrderGateway orderGateway, PaymentGateway paymentGateway) {
    this.basketGateway = basketGateway;
    this.orderGateway = orderGateway;
    this.paymentGateway = paymentGateway;
  }

  @Transactional
  public OrderPublicData checkout(long basketId, PurchaseRequest request) {
    try {
      // 1. Find the basket
      Basket basket =
          basketGateway
              .findById(basketId)
              .orElseThrow(
                  () -> new IllegalArgumentException("Basket not found with ID: " + basketId));

      // 2. Validate basket is not empty
      if (basket.isEmpty()) {
        throw new IllegalArgumentException("Cannot checkout empty basket");
      }

      // 3. Create payment request using your existing Payment entity
      CardNumber cardNumber = new CardNumber(request.creditCardNumber());
      ExpiryDate expiryDate = new ExpiryDate(request.expiryDate());
      Payment payment = new Payment(cardNumber, expiryDate, basket.getTotalPrice());

      // 4. Process payment
      PaymentComplete paymentResult = paymentGateway.processPayment(payment);

      if (!paymentResult.isSuccess()) {
        logger.warn("Payment failed for basket {}: {}", basketId, paymentResult.getErrorMessage());
        throw new IllegalArgumentException("Payment failed: " + paymentResult.getErrorMessage());
      }

      // 5. Create order from basket using your existing Order constructor
      Order order =
          new Order(
              basket.getCustomerId(),
              basket.getItems(),
              basket.getTotalPrice(),
              paymentResult.getTransactionId());

      // 6. Save order
      Order savedOrder = orderGateway.createOrder(order);

      // 7. Clear the basket after successful order creation
      basketGateway.clear(basketId);

      // 8. Log successful conversion
      logger.info(
          "Successfully converted basket {} to order {} for customer {} with transaction ID {}",
          basketId,
          savedOrder.getOrderId().asLong(),
          savedOrder.getCustomerId().asLong(),
          savedOrder.getTransactionId());

      return new OrderPublicData(savedOrder);

    } catch (InvalidCardNumber | InvalidExpiryDateException e) {
      logger.error("Invalid payment details for basket {}: {}", basketId, e.getMessage());
      throw new IllegalArgumentException("Invalid payment details: " + e.getMessage());
    } catch (Exception e) {
      logger.error("Unexpected error during checkout for basket {}: {}", basketId, e.getMessage());
      throw new IllegalArgumentException("Checkout failed: " + e.getMessage());
    }
  }
}
