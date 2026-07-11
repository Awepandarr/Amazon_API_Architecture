package com.ecommercesite.coursework.entities.payment;

public interface PaymentGateway {
  PaymentComplete processPayment(Payment payment);
}
