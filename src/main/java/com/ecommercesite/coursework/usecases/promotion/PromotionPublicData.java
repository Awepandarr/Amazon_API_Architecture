package com.ecommercesite.coursework.usecases.promotion;

import com.ecommercesite.coursework.entities.promotion.Promotion;
import com.fasterxml.jackson.annotation.JsonProperty;

public record PromotionPublicData(
    @JsonProperty("promotionId") String promotionId,
    @JsonProperty("promotionalCode") String code,
    @JsonProperty("discountPercentage") double percentage) {
  public PromotionPublicData(Promotion promotion) {
    this(
        promotion.getPromotionId().asString(),
        promotion.getPromotionalCode().asString(),
        promotion.getPromotionPercentage().asDouble());
  }
}
