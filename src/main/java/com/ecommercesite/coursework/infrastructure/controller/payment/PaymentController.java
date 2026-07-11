package com.ecommercesite.coursework.infrastructure.controller.payment;

import com.ecommercesite.coursework.infrastructure.controller.ActionLink;
import com.ecommercesite.coursework.infrastructure.controller.ApiResponse;
import com.ecommercesite.coursework.usecases.orders.OrderPublicData;
import com.ecommercesite.coursework.usecases.orders.PurchaseRequest;
import com.ecommercesite.coursework.usecases.orders.PurchaseUseCase;
import jakarta.validation.Valid;
import java.util.LinkedHashMap;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/baskets")
public class PaymentController {
  private static final Logger logger = LoggerFactory.getLogger(PaymentController.class);

  private final PurchaseUseCase purchaseUseCase;

  public PaymentController(PurchaseUseCase purchaseUseCase) {
    this.purchaseUseCase = purchaseUseCase;
  }

  @PostMapping("/{basketId}/payment")
  @ResponseStatus(HttpStatus.CREATED)
  public Map<String, Object> checkout(
      @PathVariable Long basketId, @Valid @RequestBody PurchaseRequest request) {

    OrderPublicData order = purchaseUseCase.checkout(basketId, request);
    ApiResponse<OrderPublicData> body =
        new ApiResponse<>("Order created successfully - Payment processed", order);
    Map<String, Object> response = new LinkedHashMap<>();
    response.put("data", body);
    Map<String, Object> links = new LinkedHashMap<>();
    links.put(
        "self", new ActionLink("http://localhost:8080/api/v1/orders/" + order.orderId(), "GET"));
    links.put("allOrders", new ActionLink("http://localhost:8080/api/v1/orders", "GET"));
    links.put(
        "customerOrders",
        new ActionLink(
            "http://localhost:8080/api/v1/orders/customer/" + order.customerId(), "GET"));
    links.put(
        "customer",
        new ActionLink("http://localhost:8080/api/v1/customers/" + order.customerId(), "GET"));
    links.put(
        "createNewBasket",
        new ActionLink(
            "http://localhost:8080/api/v1/baskets/customer/" + order.customerId(), "POST"));
    links.put("products", new ActionLink("http://localhost:8080/api/v1/products", "GET"));
    response.put("_links", links);
    return response;
  }
}
