package com.ecommercesite.coursework.infrastructure.controller.order;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

import com.ecommercesite.coursework.infrastructure.controller.ActionLink;
import com.ecommercesite.coursework.infrastructure.controller.ApiResponse;
import com.ecommercesite.coursework.usecases.orders.GetOrdersUseCase;
import com.ecommercesite.coursework.usecases.orders.OrderPublicData;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/orders")
public class GetOrdersController {
  private final GetOrdersUseCase getOrdersUseCase;

  public GetOrdersController(GetOrdersUseCase getOrdersUseCase) {
    this.getOrdersUseCase = getOrdersUseCase;
  }

  @GetMapping
  @ResponseStatus(HttpStatus.OK)
  public Map<String, Object> getAllOrders() {
    List<OrderPublicData> orders = getOrdersUseCase.getAllOrders();
    ApiResponse<List<OrderPublicData>> body =
        new ApiResponse<>("Orders retrieved successfully", orders);
    Map<String, Object> response = new LinkedHashMap<>();
    response.put("data", body);
    Map<String, Object> links = new LinkedHashMap<>();
    links.put(
        "self",
        new ActionLink(
            linkTo(methodOn(GetOrdersController.class).getAllOrders()).toUri().toString(), "GET"));
    links.put("products", new ActionLink("http://localhost:8080/api/v1/products", "GET"));
    links.put("customers", new ActionLink("http://localhost:8080/api/v1/customers", "GET"));

    response.put("_links", links);
    return response;
  }

  @GetMapping("/{orderId}")
  @ResponseStatus(HttpStatus.OK)
  public Map<String, Object> getOrder(@PathVariable Long orderId) {
    OrderPublicData order = getOrdersUseCase.getOrderById(orderId);
    ApiResponse<OrderPublicData> body = new ApiResponse<>("Order retrieved successfully", order);
    Map<String, Object> response = new LinkedHashMap<>();
    response.put("data", body);
    Map<String, Object> links = new LinkedHashMap<>();

    links.put(
        "self",
        new ActionLink(
            linkTo(methodOn(GetOrdersController.class).getAllOrders()).toUri().toString(), "GET"));
    links.put(
        "allOrders",
        new ActionLink(
            linkTo(methodOn(GetOrdersController.class).getAllOrders()).toUri().toString(), "GET"));
    links.put(
        "customerOrders",
        new ActionLink(
            "http://localhost:8080/api/v1/orders/customer/" + order.customerId(), "GET"));
    links.put(
        "customer",
        new ActionLink("http://localhost:8080/api/v1/customers/" + order.customerId(), "GET"));
    links.put(
        "createBasketForCustomer",
        new ActionLink(
            "http://localhost:8080/api/v1/baskets/customer/" + order.customerId(), "POST"));
    response.put("_links", links);
    return response;
  }

  @GetMapping("/customer/{customerId}")
  @ResponseStatus(HttpStatus.OK)
  public Map<String, Object> getOrdersByCustomer(@PathVariable Long customerId) {
    List<OrderPublicData> orders = getOrdersUseCase.getOrdersByCustomerId(customerId);
    ApiResponse<List<OrderPublicData>> body =
        new ApiResponse<>("Customer orders retrieved successfully", orders);
    Map<String, Object> response = new LinkedHashMap<>();
    response.put("data", body);
    Map<String, Object> links = new LinkedHashMap<>();
    links.put(
        "allOrders",
        new ActionLink(
            linkTo(methodOn(GetOrdersController.class).getAllOrders()).toUri().toString(), "GET"));
    links.put(
        "customer", new ActionLink("http://localhost:8080/api/v1/customers/" + customerId, "GET"));
    links.put(
        "customerBaskets",
        new ActionLink("http://localhost:8080/api/v1/baskets/customer/" + customerId, "GET"));
    links.put(
        "createBasket",
        new ActionLink("http://localhost:8080/api/v1/baskets/customer/" + customerId, "POST"));
    response.put("_links", links);
    return response;
  }
}
