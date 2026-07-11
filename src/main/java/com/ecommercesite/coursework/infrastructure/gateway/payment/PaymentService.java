package com.ecommercesite.coursework.infrastructure.gateway.payment;

import com.ecommercesite.coursework.entities.payment.Payment;
import com.ecommercesite.coursework.entities.payment.PaymentComplete;
import com.ecommercesite.coursework.entities.payment.PaymentGateway;
import java.util.UUID;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class PaymentService implements PaymentGateway {
  private static final Logger logger = LoggerFactory.getLogger(PaymentService.class);
  private static final long VALID_TEST_CARD = 4000056655665556L;

  @Override
  public PaymentComplete processPayment(Payment payment) {
    logger.info("Processing payment for amount: ${}", payment.getAmount());
    if (!payment.getCardNumber().isValid()) {
      logger.warn("Payment failed: Invalid card number (Luhn algorithm validation failed)");
      return PaymentComplete.failure(
          "Invalid credit card number - failed Luhn algorithm validation");
    }
    if (!payment.getExpiryDate().isValid()) {
      logger.warn(
          "Payment failed: Card expired or invalid expiry date: {}",
          payment.getExpiryDate().asString());
      return PaymentComplete.failure("Credit card has expired or invalid expiry date");
    }
    if (payment.getCardNumber().asLong() == VALID_TEST_CARD) {
      logger.info("Using valid test card");
    }
    String transactionId = UUID.randomUUID().toString();
    logger.info(
        "✅ Payment successful: Transaction ID {} for card ending in {} - Amount: ${}",
        transactionId,
        getLastFourDigits(payment.getCardNumber().asString()),
        payment.getAmount());

    return PaymentComplete.success(transactionId);
  }

  private String getLastFourDigits(String cardNumber) {
    if (cardNumber.length() >= 4) {
      return cardNumber.substring(cardNumber.length() - 4);
    }
    return cardNumber;
  }
}
