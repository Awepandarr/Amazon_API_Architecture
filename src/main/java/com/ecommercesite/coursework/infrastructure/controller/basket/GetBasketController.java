package com.ecommercesite.coursework.infrastructure.controller.basket;

import com.ecommercesite.coursework.entities.customer.exception.InvalidCustomerIdException;
import com.ecommercesite.coursework.entities.product.exceptions.InvalidIdException;
import com.ecommercesite.coursework.infrastructure.controller.ActionLink;
import com.ecommercesite.coursework.infrastructure.controller.ApiResponse;
import com.ecommercesite.coursework.usecases.basket.*;
import com.ecommercesite.coursework.usecases.customer.CustomerNotFound;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

@RestController
@RequestMapping("/api/v1/baskets")
public class GetBasketController {

  private final GetBasketUseCase getBasketUseCase;

  public GetBasketController(GetBasketUseCase getBasketUseCase) {

    this.getBasketUseCase = getBasketUseCase;
  }

  @GetMapping("/customer/{customerId}")
  @ResponseStatus(HttpStatus.OK)
  public Map<String, Object> getBasketsByCustomer(
      @PathVariable long customerId, @PageableDefault(size = 10) Pageable pageable)
      throws InvalidIdException, CustomerNotFound, InvalidCustomerIdException {
    List<BasketPublicData> baskets =
        getBasketUseCase.getBasketsByCustomerIdWithPagination(customerId, pageable);
    ApiResponse<List<BasketPublicData>> body =
        new ApiResponse<>("Customer baskets retrieved successfully", baskets);
    Map<String, Object> response = new LinkedHashMap<>();
    response.put("data", body);
    Map<String, Object> pageInfo = new LinkedHashMap<>();
    pageInfo.put("size", pageable.getPageSize());
    pageInfo.put("number", pageable.getPageNumber());
    pageInfo.put("numberOfElements", baskets.size());
    response.put("page", pageInfo);
    Map<String, Object> links = new LinkedHashMap<>();
    links.put(
        "self",
        new ActionLink(
            UriComponentsBuilder.fromUriString(
                    "http://localhost:8080/api/v1/baskets/customer/" + customerId)
                .queryParam("page", pageable.getPageNumber())
                .queryParam("size", pageable.getPageSize())
                .toUriString(),
            "GET"));
    links.put(
        "createBasket",
        new ActionLink("http://localhost:8080/api/v1/baskets/customer/" + customerId, "POST"));
    links.put(
        "customer", new ActionLink("http://localhost:8080/api/v1/customers/" + customerId, "GET"));
    links.put(
        "customerOrders",
        new ActionLink("http://localhost:8080/api/v1/orders/customer/" + customerId, "GET"));
    response.put("_links", links);
    return response;
  }
}
