package com.ecommercesite.coursework.usecases.basket;

import com.ecommercesite.coursework.entities.basket.Basket;
import com.ecommercesite.coursework.entities.basket.BasketGateway;
import com.ecommercesite.coursework.entities.basket.BasketId;
import com.ecommercesite.coursework.entities.customer.CustomerGateway;
import com.ecommercesite.coursework.entities.customer.CustomerId;
import com.ecommercesite.coursework.entities.customer.exception.InvalidCustomerIdException;
import com.ecommercesite.coursework.entities.product.ProductGateway;
import com.ecommercesite.coursework.entities.product.exceptions.InvalidIdException;
import com.ecommercesite.coursework.entities.promotion.Promotion;
import com.ecommercesite.coursework.usecases.customer.CustomerNotFound;
import com.ecommercesite.coursework.usecases.promotion.PromotionCodeException;
import jakarta.transaction.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class CreateBasketUseCase {
  private static final Logger logger = LoggerFactory.getLogger(CreateBasketUseCase.class);

  private final BasketGateway basketGateway;
  private final CustomerGateway customerGateway;
  private final ProductGateway productGateway;

  public CreateBasketUseCase(
      BasketGateway basketGateway, CustomerGateway customerGateway, ProductGateway productGateway) {
    this.basketGateway = basketGateway;
    this.customerGateway = customerGateway;
    this.productGateway = productGateway;
  }

  @Transactional
  public BasketPublicData createBasket(long customerId)
      throws InvalidIdException, CustomerNotFound, InvalidCustomerIdException {
    CustomerId customerIdObj = new CustomerId(customerId);
    if (!customerGateway.existById(customerIdObj)) {
      throw new CustomerNotFound(customerId);
    }

    Basket basket = new Basket(BasketId.NONE, customerIdObj);
    Basket createdBasket = basketGateway.createBasket(basket);

    logger.info(
        "Created new basket {} for customer {}", createdBasket.getId().asLong(), customerId);
    return new BasketPublicData(createdBasket);
  }

  @Transactional
  public BasketPublicData applyPromotions(long basketId, String promotionCode)
      throws PromotionCodeException {
    Basket basket =
        basketGateway
            .findById(basketId)
            .orElseThrow(() -> new IllegalArgumentException("Basket not found"));

    // Handle empty or null promotion code (removes promotion)
    if (promotionCode == null || promotionCode.trim().isEmpty()) {
      basket.applyPromotion(Promotion.NONE);
      Basket updatedBasket = basketGateway.createBasket(basket);
      logger.info("Removed promotion from basket {}", basketId);
      return new BasketPublicData(updatedBasket);
    }

    Promotion promotion = mapPromotionCode(promotionCode.trim().toUpperCase());
    basket.applyPromotion(promotion);

    Basket updatedBasket = basketGateway.createBasket(basket);

    Basket freshBasket =
        basketGateway
            .findById(basketId)
            .orElseThrow(
                () ->
                    new IllegalArgumentException("Failed to reload basket after promotion update"));

    logger.info(
        "Applied promotion {} to basket {} - Items before: {}, Items after: {}",
        promotionCode,
        basketId,
        basket.getItemCount(),
        freshBasket.getItemCount());

    return new BasketPublicData(freshBasket);
  }

  private Promotion mapPromotionCode(String code) throws PromotionCodeException {
    return switch (code) {
      case "DISCOUNT10" -> Promotion.DISCOUNT10;
      case "DISCOUNT20" -> Promotion.DISCOUNT20;
      default -> throw new PromotionCodeException("Invalid code");
    };
  }
}
