package com.ecommercesite.coursework.entities.payment;

import com.ecommercesite.coursework.entities.payment.exception.InvalidCardNumber;
import java.util.Objects;

public class CardNumber {
  private final long number;
  public static final CardNumber NONE = new CardNumber();

  private CardNumber() {
    this.number = 0L;
  }

  public CardNumber(long number) throws InvalidCardNumber {
    if (number <= 0) {
      throw new InvalidCardNumber("Card Number is not valid");
    }
    if (!isValidLuhn(Long.toString(number))) {
      throw new InvalidCardNumber("Card Number fails Luhn algorithm validation");
    }
    this.number = number;
  }

  public CardNumber(String number) throws InvalidCardNumber {
    if (number == null || number.trim().isEmpty()) {
      throw new InvalidCardNumber("Card Number cannot be empty");
    }
    try {
      String trimmedNumber = number.replaceAll("\\s+", "");
      this.number = Long.parseLong(trimmedNumber);
      if (this.number <= 0) {
        throw new InvalidCardNumber("Card Number cannot be negative or zero");
      }
    } catch (NumberFormatException e) {
      throw new IllegalArgumentException("Credit Card Number must be a series of numbers");
    }
  }

  public long asLong() {
    return number;
  }

  public String asString() {
    return Long.toString(number);
  }

  public boolean isValid() {
    return isValidLuhn(Long.toString(number));
  }

  private boolean isValidLuhn(String str) {
    int[] ints = new int[str.length()];
    for (int i = 0; i < str.length(); i++) {
      ints[i] = Integer.parseInt(str.substring(i, i + 1));
    }
    for (int i = ints.length - 2; i >= 0; i = i - 2) {
      int j = ints[i];
      j = j * 2;
      if (j > 9) {
        j = j % 10 + 1;
      }
      ints[i] = j;
    }
    int sum = 0;
    for (int i = 0; i < ints.length; i++) {
      sum += ints[i];
    }
    return sum % 10 == 0;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    CardNumber that = (CardNumber) o;
    return number == that.number;
  }

  @Override
  public int hashCode() {
    return Objects.hash(number);
  }

  @Override
  public String toString() {
    String cardString = Long.toString(number);
    return "CreditCardNumber{"
        + "****"
        + cardString.substring(Math.max(0, cardString.length() - 4))
        + "}";
  }
}
