package com.ecommercesite.coursework.infrastructure.controller.promotion;

import com.ecommercesite.coursework.infrastructure.controller.ActionLink;
import com.ecommercesite.coursework.infrastructure.controller.ApiResponse;
import com.ecommercesite.coursework.usecases.basket.BasketPublicData;
import com.ecommercesite.coursework.usecases.basket.CreateBasketUseCase;
import com.ecommercesite.coursework.usecases.promotion.PromotionApplied;
import com.ecommercesite.coursework.usecases.promotion.PromotionCodeException;
import jakarta.validation.Valid;
import java.util.LinkedHashMap;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/baskets")
public class ApplyPromotionController {
  private final CreateBasketUseCase createBasketUseCase;

  public ApplyPromotionController(CreateBasketUseCase createBasketUseCase) {
    this.createBasketUseCase = createBasketUseCase;
  }

  @PostMapping("/{basketId}/promotions")
  @ResponseStatus(HttpStatus.OK)
  public Map<String, Object> applyPromotion(
      @PathVariable("basketId") Long basketId, @Valid @RequestBody PromotionApplied request)
      throws PromotionCodeException {
    BasketPublicData basket =
        createBasketUseCase.applyPromotions(basketId, request.promotionCode());
    ApiResponse<BasketPublicData> body =
        new ApiResponse<>("Promotion applied successfully", basket);
    Map<String, Object> response = new LinkedHashMap<>();
    response.put("data", body);
    Map<String, Object> links = new LinkedHashMap<>();
    links.put("self", new ActionLink("http://localhost:8080/api/v1/baskets/" + basketId, "GET"));
    links.put(
        "removePromotion",
        new ActionLink(
            "http://localhost:8080/api/v1/baskets/" + basketId + "/promotions", "DELETE"));
    links.put(
        "addItem",
        new ActionLink("http://localhost:8080/api/v1/baskets/" + basketId + "/items", "POST"));
    if (!basket.isEmpty()) {
      links.put(
          "purchase",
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
