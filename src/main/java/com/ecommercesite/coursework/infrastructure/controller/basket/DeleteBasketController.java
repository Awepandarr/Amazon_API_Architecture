package com.ecommercesite.coursework.infrastructure.controller.basket;

import com.ecommercesite.coursework.infrastructure.controller.ActionLink;
import com.ecommercesite.coursework.infrastructure.controller.ApiResponse;
import com.ecommercesite.coursework.usecases.basket.*;
import java.util.LinkedHashMap;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/baskets")
public class DeleteBasketController {

  private final DeleteBasketUseCase deleteBasketUseCase;

  public DeleteBasketController(
      CreateBasketUseCase createBasketUseCase,
      GetBasketUseCase getBasketUseCase,
      UpdateBasketUseCase updateBasketUseCase,
      DeleteBasketUseCase deleteBasketUseCase) {
    this.deleteBasketUseCase = deleteBasketUseCase;
  }

  @DeleteMapping("/{basketId}/items/{productId}")
  @ResponseStatus(HttpStatus.OK)
  public Map<String, Object> removeProductFromBasket(
      @PathVariable long basketId, @PathVariable long productId) throws BasketNotFound {
    BasketPublicData basket = deleteBasketUseCase.removeProductFromBasket(basketId, productId);
    ApiResponse<BasketPublicData> body = new ApiResponse<>("Basket cleared successfully", basket);
    Map<String, Object> response = new LinkedHashMap<>();
    response.put("data", body);
    Map<String, Object> links = new LinkedHashMap<>();
    links.put(
        "self", new ActionLink("http://localhost:8080/api/v1/baskets/" + basket.basketId(), "GET"));
    links.put(
        "addItem",
        new ActionLink(
            "http://localhost:8080/api/v1/baskets/" + basket.basketId() + "/items", "POST"));
    links.put(
        "customerBaskets",
        new ActionLink(
            "http://localhost:8080/api/v1/baskets/customer/" + basket.customerId(), "GET"));
    links.put(
        "customer",
        new ActionLink("http://localhost:8080/api/v1/customers/" + basket.customerId(), "GET"));
    links.put(
        "applyPromotion",
        new ActionLink(
            "http://localhost:8080/api/v1/baskets/" + basket.basketId() + "/promotions", "POST"));
    if (!basket.isEmpty()) {
      links.put(
          "clearBasket",
          new ActionLink(
              "http://localhost:8080/api/v1/baskets/" + basket.basketId() + "/items", "DELETE"));
      links.put(
          "payment",
          new ActionLink(
              "http://localhost:8080/api/v1/baskets/" + basket.basketId() + "/payment", "POST"));
    }
    if (basket.promotionalCode() != null) {
      links.put(
          "removePromotion",
          new ActionLink(
              "http://localhost:8080/api/v1/baskets/" + basket.basketId() + "/promotions",
              "DELETE"));
    }
    response.put("_links", links);
    return response;
  }

  @DeleteMapping("/{basketId}/items")
  @ResponseStatus(HttpStatus.OK)
  public Map<String, Object> clearBasket(@PathVariable long basketId) {
    BasketPublicData basket = deleteBasketUseCase.clearBasket(basketId);

    // Create API response
    ApiResponse<BasketPublicData> body = new ApiResponse<>("Basket cleared successfully", basket);
    Map<String, Object> response = new LinkedHashMap<>();
    response.put("data", body);
    Map<String, Object> links = new LinkedHashMap<>();
    links.put(
        "self", new ActionLink("http://localhost:8080/api/v1/baskets/" + basket.basketId(), "GET"));
    links.put(
        "addItem",
        new ActionLink(
            "http://localhost:8080/api/v1/baskets/" + basket.basketId() + "/items", "POST"));
    links.put(
        "customerBaskets",
        new ActionLink(
            "http://localhost:8080/api/v1/baskets/customer/" + basket.customerId(), "GET"));
    response.put("_links", links);
    return response;
  }
}
