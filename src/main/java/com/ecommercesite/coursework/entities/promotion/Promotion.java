package com.ecommercesite.coursework.entities.promotion;

import com.ecommercesite.coursework.entities.promotion.exception.InvalidPromotionalCodeException;
import com.ecommercesite.coursework.entities.promotion.exception.InvalidPromotionalPercentage;

public class Promotion {
  private final PromotionId promotionId;
  private final PromotionalCode promotionalCode;
  private final PromotionDiscountPercentage promotionPercentage;
  public static final Promotion NONE = new Promotion();

  private Promotion() {
    this.promotionId = PromotionId.NONE;
    this.promotionalCode = PromotionalCode.NONE;
    this.promotionPercentage = PromotionDiscountPercentage.NONE;
  }

  public Promotion(PromotionalCode code, PromotionDiscountPercentage percentage) {
    this.promotionId = PromotionId.NONE;
    this.promotionalCode = code;
    this.promotionPercentage = percentage;
  }

  public static final Promotion DISCOUNT10;

  static {
    try {
      DISCOUNT10 =
          new Promotion(new PromotionalCode("DISCOUNT10"), new PromotionDiscountPercentage(10.0));
    } catch (InvalidPromotionalCodeException | InvalidPromotionalPercentage e) {
      throw new RuntimeException(e);
    }
  }

  public static final Promotion DISCOUNT20;

  static {
    try {
      DISCOUNT20 =
          new Promotion(new PromotionalCode("DISCOUNT20"), new PromotionDiscountPercentage(20.0));
    } catch (InvalidPromotionalCodeException | InvalidPromotionalPercentage e) {
      throw new RuntimeException(e);
    }
  }

  public double calculateDiscount(double originalAmount) {
    return originalAmount * (promotionPercentage.asDouble() / 100.0);
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    Promotion promotion = (Promotion) o;
    return promotionId.equals(promotion.promotionId);
  }

  @Override
  public int hashCode() {
    return promotionId.hashCode();
  }

  @Override
  public String toString() {
    return promotionalCode.toString();
  }

  public PromotionId getPromotionId() {
    return this.promotionId;
  }

  public PromotionalCode getPromotionalCode() {
    return this.promotionalCode;
  }

  public PromotionDiscountPercentage getPromotionPercentage() {
    return this.promotionPercentage;
  }
}
