package com.ecommercesite.coursework.entities.payment;

import java.util.Objects;

public class Payment {
  private final CardNumber cardNumber;
  private final ExpiryDate expiryDate;
  private final double amount;

  public Payment(CardNumber cardNumber, ExpiryDate expiryDate, double amount) {
    if (amount <= 0) {
      throw new IllegalArgumentException("Amount must be positive");
    }
    this.cardNumber = cardNumber;
    this.expiryDate = expiryDate;
    this.amount = amount;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    Payment that = (Payment) o;
    return Double.compare(that.amount, amount) == 0
        && Objects.equals(cardNumber, that.cardNumber)
        && Objects.equals(expiryDate, that.expiryDate);
  }

  @Override
  public int hashCode() {
    return Objects.hash(cardNumber, expiryDate, amount);
  }

    public CardNumber getCardNumber() {
        return this.cardNumber;
    }

    public ExpiryDate getExpiryDate() {
        return this.expiryDate;
    }

    public double getAmount() {
        return this.amount;
    }
}
