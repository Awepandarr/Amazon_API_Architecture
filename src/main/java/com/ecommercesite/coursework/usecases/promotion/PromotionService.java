package com.ecommercesite.coursework.usecases.promotion;

import com.ecommercesite.coursework.entities.promotion.Promotion;
import org.springframework.stereotype.Service;

@Service
public class PromotionService {

  public Promotion findPromotionByCode(String code) throws PromotionCodeException {
    if (code == null || code.trim().isEmpty()) {
      throw new PromotionCodeException("Promotion code cannot be empty");
    }

    String upperCode = code.toUpperCase().trim();

    // Check against available promotions
    switch (upperCode) {
      case "DISCOUNT10":
        return Promotion.DISCOUNT10;
      case "DISCOUNT20":
        return Promotion.DISCOUNT20;
      default:
        throw new PromotionCodeException("Invalid promotion code: " + code);
    }
  }

  public double calculateDiscountedPrice(double originalPrice, Promotion promotion) {
    if (promotion == null || promotion == Promotion.NONE) {
      return originalPrice;
    }

    double discount = promotion.calculateDiscount(originalPrice);
    return originalPrice - discount;
  }

  public boolean isValidPromotionCode(String code) {
    try {
      findPromotionByCode(code);
      return true;
    } catch (PromotionCodeException e) {
      throw new RuntimeException(e);
    }
  }
}
