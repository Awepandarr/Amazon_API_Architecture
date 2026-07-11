package com.ecommercesite.coursework.entities.payment;

import com.ecommercesite.coursework.entities.payment.exception.InvalidExpiryDateException;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;

public class ExpiryDate {
  private final YearMonth expiryDate;
  public static final ExpiryDate NONE = new ExpiryDate();

  private ExpiryDate() {
    this.expiryDate = YearMonth.of(1900, 1);
  }

  public ExpiryDate(String expiry) throws InvalidExpiryDateException {
    if (expiry == null || expiry.trim().isEmpty()) {
      throw new InvalidExpiryDateException("ExpiryDate cannot be null or empty");
    }
    try {
      this.expiryDate = YearMonth.parse(expiry, DateTimeFormatter.ofPattern("MM/yy"));
    } catch (Exception e) {
      throw new InvalidExpiryDateException("Expiry date must be in MM/yy format");
    }
  }


  public boolean isValid() {
    return expiryDate.isAfter(YearMonth.now()) || expiryDate.equals(YearMonth.now());
  }

  public String asString() {
    return expiryDate.format(DateTimeFormatter.ofPattern("MM/yy"));
  }


  @Override
  public boolean equals(Object o) {
    if (o == this) {
      return true;
    }
    if (!(o instanceof ExpiryDate other)) {
      return false;
    }
      return this.expiryDate.equals(other.expiryDate);
  }

  @Override
  public int hashCode() {
    return expiryDate.hashCode();
  }

  @Override
  public String toString() {
    return "ExpiryDate{" + asString() + "}";
  }
}
