package com.ecommercesite.coursework.infrastructure.controller.promotion;

import com.ecommercesite.coursework.infrastructure.controller.ActionLink;
import com.ecommercesite.coursework.infrastructure.controller.ApiResponse;
import com.ecommercesite.coursework.usecases.basket.BasketPublicData;
import com.ecommercesite.coursework.usecases.basket.CreateBasketUseCase;
import com.ecommercesite.coursework.usecases.promotion.PromotionCodeException;
import java.util.LinkedHashMap;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/baskets")
public class RemovePromotionController {
  private final CreateBasketUseCase createBasketUseCase;

  public RemovePromotionController(CreateBasketUseCase createBasketUseCase) {
    this.createBasketUseCase = createBasketUseCase;
  }

  @DeleteMapping("/{basketId}/promotions")
  @ResponseStatus(HttpStatus.OK)
  public Map<String, Object> removePromotion(@PathVariable Long basketId)
      throws PromotionCodeException {
    BasketPublicData basket = createBasketUseCase.applyPromotions(basketId, "");
    ApiResponse<BasketPublicData> body = new ApiResponse<>("PromotionCode removed", basket);
    Map<String, Object> response = new LinkedHashMap<>();
    response.put("data", body);
    Map<String, Object> links = new LinkedHashMap<>();
    links.put("self", new ActionLink("http://localhost:8080/api/v1/baskets/" + basketId, "GET"));
    links.put(
        "applyPromotion",
        new ActionLink("http://localhost:8080/api/v1/baskets/" + basketId + "/promotions", "POST"));
    links.put(
        "addItem",
        new ActionLink("http://localhost:8080/api/v1/baskets/" + basketId + "/items", "POST"));
    if (!basket.isEmpty()) {
      links.put(
          "checkout",
          new ActionLink("http://localhost:8080/api/v1/baskets/" + basketId + "/payment", "POST"));
    }
    links.put(
        "customerBaskets",
        new ActionLink(
            "http://localhost:8080/api/v1/baskets/customer/" + basket.customerId(), "GET"));
    response.put("_links", links);
    return response;
  }
}
