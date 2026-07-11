package com.ecommercesite.coursework.entities.promotion;

import com.ecommercesite.coursework.entities.promotion.exception.InvalidPromotionalPercentage;
import java.util.Objects;

public class PromotionDiscountPercentage {
  private final double percentage;
  public static final PromotionDiscountPercentage NONE = new PromotionDiscountPercentage();

  private PromotionDiscountPercentage() {
    this.percentage = 0.0;
  }

  public PromotionDiscountPercentage(double percentage) throws InvalidPromotionalPercentage {
    if (percentage < 0.0 || percentage > 100.0) {
      throw new InvalidPromotionalPercentage("Percentage should be between 0 to 100");
    }
    this.percentage = percentage;
  }

  public double asDouble() {
    return this.percentage;
  }

  public String asString() {
    return String.format("%.1f%%", percentage);
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    PromotionDiscountPercentage that = (PromotionDiscountPercentage) o;
    return Double.compare(that.percentage, percentage) == 0;
  }

  @Override
  public int hashCode() {
    return Objects.hash(percentage);
  }

  @Override
  public String toString() {
    return String.format("promotionPercentage:%.1f%%", percentage);
  }
}
