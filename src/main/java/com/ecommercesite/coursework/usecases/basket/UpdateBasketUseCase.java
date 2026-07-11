package com.ecommercesite.coursework.usecases.basket;

import com.ecommercesite.coursework.entities.basket.Basket;
import com.ecommercesite.coursework.entities.basket.BasketGateway;
import com.ecommercesite.coursework.entities.customer.CustomerGateway;
import com.ecommercesite.coursework.entities.product.Product;
import com.ecommercesite.coursework.entities.product.ProductGateway;
import jakarta.transaction.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class UpdateBasketUseCase {
  private static final Logger logger = LoggerFactory.getLogger(UpdateBasketUseCase.class);

  private final BasketGateway basketGateway;
  private final CustomerGateway customerGateway;
  private final ProductGateway productGateway;

  public UpdateBasketUseCase(
      BasketGateway basketGateway, CustomerGateway customerGateway, ProductGateway productGateway) {
    this.basketGateway = basketGateway;
    this.customerGateway = customerGateway;
    this.productGateway = productGateway;
  }

  @Transactional
  public BasketPublicData addProductToBasket(long basketId, long productId, int quantity) {
    if (quantity <= 0) {
      throw new IllegalArgumentException("Quantity must be positive");
    }
    Basket basket =
        basketGateway
            .findById(basketId)
            .orElseThrow(() -> new IllegalArgumentException("Basket not found"));

    // Get the product
    Product product =
        productGateway
            .findById(productId)
            .orElseThrow(() -> new IllegalArgumentException("Product not found"));

    for (int i = 0; i < quantity; i++) {
      basket.addItem(product);
    }

    Basket updatedBasket = basketGateway.createBasket(basket);
    Basket refreshedBasket =
        basketGateway
            .findById(basketId)
            .orElseThrow(() -> new IllegalArgumentException("Failed to refresh basket"));
    logger.info("Added {} units of product {} to basket {}", quantity, productId, basketId);
    return new BasketPublicData(refreshedBasket);
  }
}
