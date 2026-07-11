package com.ecommercesite.coursework.entities.promotion;

import com.ecommercesite.coursework.entities.promotion.exception.InvalidPromotionalCodeException;
import java.util.Objects;
import java.util.regex.Pattern;

public class PromotionalCode {
  private static final Pattern CODE_PATTERN = Pattern.compile("^[A-Za-z0-9]{6,20}$");
  private final String promoCode;
  public static final PromotionalCode NONE = new PromotionalCode();

  private PromotionalCode() {
    this.promoCode = " ";
  }

  public PromotionalCode(String code) throws InvalidPromotionalCodeException {
    if (code == null || code.trim().isEmpty()) {
      throw new IllegalArgumentException("Promotional code cannot be null or empty");
    }

    String upperCaseCode = code.toUpperCase().trim();
    if (!CODE_PATTERN.matcher(upperCaseCode).matches()) {
      throw new InvalidPromotionalCodeException("PromotionalCode is Invalid");
    }
    this.promoCode = upperCaseCode;
  }

  public String asString() {
    return promoCode;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    PromotionalCode that = (PromotionalCode) o;
    return Objects.equals(promoCode, that.promoCode);
  }

  @Override
  public int hashCode() {
    return Objects.hash(promoCode);
  }

  @Override
  public String toString() {
    return promoCode.isEmpty() ? "[PROTECTED]" : promoCode;
  }
}
