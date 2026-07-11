package com.ecommercesite.coursework.infrastructure.controller.basket;

import com.ecommercesite.coursework.entities.customer.exception.InvalidCustomerIdException;
import com.ecommercesite.coursework.entities.product.exceptions.InvalidIdException;
import com.ecommercesite.coursework.infrastructure.controller.ActionLink;
import com.ecommercesite.coursework.infrastructure.controller.ApiResponse;
import com.ecommercesite.coursework.usecases.basket.*;
import com.ecommercesite.coursework.usecases.customer.CustomerNotFound;
import jakarta.validation.Valid;
import java.util.LinkedHashMap;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/baskets")
public class CreateBasketController {
  private final CreateBasketUseCase createBasketUseCase;
  private final UpdateBasketUseCase updateBasketUseCase;

  public CreateBasketController(
      CreateBasketUseCase createBasketUseCase, UpdateBasketUseCase updateBasketUseCase) {
    this.createBasketUseCase = createBasketUseCase;
    this.updateBasketUseCase = updateBasketUseCase;
  }

  @PostMapping("/{basketId}/items")
  @ResponseStatus(HttpStatus.OK)
  public Map<String, Object> addProductToBasket(
      @PathVariable long basketId, @Valid @RequestBody AddProductRequest request) {
    BasketPublicData basket =
        updateBasketUseCase.addProductToBasket(basketId, request.productId(), request.quantity());
    ApiResponse<BasketPublicData> body =
        new ApiResponse<>("Product added to basket successfully", basket);
    Map<String, Object> response = new LinkedHashMap<>();
    response.put("data", body);
    Map<String, Object> links = new LinkedHashMap<>();
    links.put(
        "self", new ActionLink("http://localhost:8080/api/v1/baskets/" + basket.basketId(), "GET"));
    links.put(
        "removeItem",
        new ActionLink(
            "http://localhost:8080/api/v1/baskets/"
                + basket.basketId()
                + "/items/"
                + request.productId(),
            "DELETE"));
    links.put(
        "applyPromotion",
        new ActionLink(
            "http://localhost:8080/api/v1/baskets/" + basket.basketId() + "/promotions", "POST"));
    links.put(
        "clearBasket",
        new ActionLink(
            "http://localhost:8080/api/v1/baskets/" + basket.basketId() + "/items", "DELETE"));
    links.put(
        "payment",
        new ActionLink(
            "http://localhost:8080/api/v1/baskets/" + basket.basketId() + "/payment", "POST"));
    response.put("_links", links);
    return response;
  }

  @PostMapping("/customer/{customerId}")
  @ResponseStatus(HttpStatus.CREATED)
  public Map<String, Object> createBasket(@PathVariable long customerId)
      throws InvalidIdException, CustomerNotFound, InvalidCustomerIdException {
    BasketPublicData basket = createBasketUseCase.createBasket(customerId);
    ApiResponse<BasketPublicData> body = new ApiResponse<>("Basket created successfully", basket);
    Map<String, Object> response = new java.util.HashMap<>(Map.of("data", body));
    Map<String, Object> links = new LinkedHashMap<>();
    links.put(
        "self", new ActionLink("http://localhost:8080/api/v1/baskets/" + basket.basketId(), "GET"));
    links.put(
        "addItem",
        new ActionLink(
            "http://localhost:8080/api/v1/baskets/" + basket.basketId() + "/items", "POST"));
    links.put(
        "clearBasket",
        new ActionLink(
            "http://localhost:8080/api/v1/baskets/" + basket.basketId() + "/items", "DELETE"));
    links.put(
        "applyPromotion",
        new ActionLink(
            "http://localhost:8080/api/v1/baskets/" + basket.basketId() + "/promotions", "POST"));
    links.put(
        "customerBaskets",
        new ActionLink("http://localhost:8080/api/v1/baskets/customer/" + customerId, "GET"));
    links.put(
        "customer", new ActionLink("http://localhost:8080/api/v1/customers/" + customerId, "GET"));
    response.put("_links", links);
    return response;
  }
}
