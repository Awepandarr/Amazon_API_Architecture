package com.ecommercesite.coursework.usecases.basket;

import com.ecommercesite.coursework.entities.basket.Basket;
import com.ecommercesite.coursework.entities.basket.BasketGateway;
import com.ecommercesite.coursework.entities.customer.CustomerGateway;
import com.ecommercesite.coursework.entities.product.Product;
import com.ecommercesite.coursework.entities.product.ProductGateway;
import jakarta.transaction.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class DeleteBasketUseCase {
  private static final Logger logger = LoggerFactory.getLogger(DeleteBasketUseCase.class);

  private final BasketGateway basketGateway;
  private final CustomerGateway customerGateway;
  private final ProductGateway productGateway;

  public DeleteBasketUseCase(
      BasketGateway basketGateway, CustomerGateway customerGateway, ProductGateway productGateway) {
    this.basketGateway = basketGateway;
    this.customerGateway = customerGateway;
    this.productGateway = productGateway;
  }

  @Transactional
  public BasketPublicData clearBasket(long basketId) {
    Basket existingBasket =
        basketGateway
            .findById(basketId)
            .orElseThrow(() -> new IllegalArgumentException("Basket not found"));

    basketGateway.clear(basketId);

    // Create an empty basket with the same ID and customer
    Basket emptyBasket = new Basket(existingBasket.getId(), existingBasket.getCustomerId());

    logger.info("Cleared all items from basket {}", basketId);
    return new BasketPublicData(emptyBasket);
  }

  @Transactional
  public BasketPublicData removeProductFromBasket(long basketId, long productId)
      throws BasketNotFound {
    Basket basket =
        basketGateway.findById(basketId).orElseThrow(() -> new BasketNotFound("Basket not found"));

    Product product =
        productGateway
            .findById(productId)
            .orElseThrow(() -> new BasketNotFound("Product not found"));

    basket.removeItem(product);
    Basket updatedBasket = basketGateway.createBasket(basket);

    logger.info("Removed product {} from basket {}", productId, basketId);
    return new BasketPublicData(updatedBasket);
  }
}
