package com.ecommercesite.coursework.usecases;

import static org.junit.jupiter.api.Assertions.*;

import com.ecommercesite.coursework.entities.payment.CardNumber;
import com.ecommercesite.coursework.entities.payment.ExpiryDate;
import com.ecommercesite.coursework.entities.payment.Payment;
import com.ecommercesite.coursework.entities.payment.exception.InvalidCardNumber;
import org.junit.jupiter.api.Test;

class PaymentTest {

  @Test
  void shouldValidateCreditCardWithLuhnAlgorithm() throws Exception {
    // Test the advanced feature - Luhn algorithm

    // Valid test card number
    CardNumber validCard = new CardNumber(4000056655665556L);
    assertTrue(validCard.isValid(), "Valid card should pass Luhn check");

    // Invalid card number
    assertThrows(
        InvalidCardNumber.class,
        () -> {
          new CardNumber(1234567890123456L); // Fails Luhn algorithm
        });

    System.out.println("✅ Luhn algorithm validation works without external payment service");
  }

  @Test
  void shouldValidateExpiryDates() throws Exception {
    // Valid future date
    ExpiryDate futureDate = new ExpiryDate("12/30");
    assertTrue(futureDate.isValid(), "Future date should be valid");

    // Invalid past date
    ExpiryDate pastDate = new ExpiryDate("01/20");
    assertFalse(pastDate.isValid(), "Past date should be invalid");

    System.out.println("✅ Date validation works without external calendar service");
  }

  @Test
  void shouldCreateValidPayment() throws Exception {
    // Test payment domain object
    CardNumber card = new CardNumber(4000056655665556L);
    ExpiryDate expiry = new ExpiryDate("12/27");
    double amount = 99.99;

    Payment payment = new Payment(card, expiry, amount);

    assertNotNull(payment);
    assertEquals(99.99, payment.getAmount());
    assertTrue(payment.getCardNumber().isValid());
    assertTrue(payment.getExpiryDate().isValid());

    System.out.println("✅ Payment business rules work in isolation");
  }
}
