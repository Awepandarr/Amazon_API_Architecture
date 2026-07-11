package com.ecommercesite.coursework.entities.promotion;

import com.ecommercesite.coursework.entities.promotion.exception.InvalidPromotionalId;
import java.util.Objects;

public class PromotionId {
  private final long promotionId;
  public static final PromotionId NONE = new PromotionId();

  public PromotionId() {
    this.promotionId = 0;
  }

  public PromotionId(long promotionId) throws InvalidPromotionalId {
    if (promotionId < 0) {
      throw new InvalidPromotionalId(promotionId);
    }
    this.promotionId = promotionId;
  }

  public long asLong() {
    return promotionId;
  }

  public String asString() {
    return Long.toString(promotionId);
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    PromotionId that = (PromotionId) o;
    return promotionId == that.promotionId;
  }

  @Override
  public int hashCode() {
    return Objects.hash(promotionId);
  }

  @Override
  public String toString() {
    return String.format("promotionId:%d", promotionId);
  }
}
