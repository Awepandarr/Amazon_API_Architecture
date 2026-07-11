package com.ecommercesite.coursework.infrastructure.controller.customer;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

import com.ecommercesite.coursework.entities.customer.exception.InvalidCustomerIdException;
import com.ecommercesite.coursework.entities.product.exceptions.InvalidIdException;
import com.ecommercesite.coursework.entities.product.exceptions.InvalidNameException;
import com.ecommercesite.coursework.infrastructure.controller.ActionLink;
import com.ecommercesite.coursework.infrastructure.controller.ApiResponse;
import com.ecommercesite.coursework.usecases.customer.CustomerPublicData;
import com.ecommercesite.coursework.usecases.customer.GetAllCustomers;
import com.ecommercesite.coursework.usecases.customer.GetCustomerUseCase;
import com.ecommercesite.coursework.usecases.product.NotFoundException;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

@RestController
@RequestMapping("/api/v1/customers")
public class GetCustomerController {

  private final GetCustomerUseCase getCustomerUseCase;
  private final GetAllCustomers getAllCustomers;

  public GetCustomerController(
      GetCustomerUseCase getCustomerUseCase, GetAllCustomers getAllCustomers) {
    this.getCustomerUseCase = getCustomerUseCase;
    this.getAllCustomers = getAllCustomers;
  }

  @GetMapping
  @ResponseStatus(HttpStatus.OK)
  public Map<String, Object> getAllCustomers(@PageableDefault(size = 2) Pageable pageable) {
    // Get the paginated customers using the use case
    Page<CustomerPublicData> page = getAllCustomers.execute(pageable);

    // Create the API response body
    ApiResponse<List<CustomerPublicData>> body =
        new ApiResponse<>("Customers retrieved successfully", page.getContent());

    // Create the response map
    Map<String, Object> response = new LinkedHashMap<>();
    response.put("data", body);

    Map<String, Object> links = new LinkedHashMap<>();

    links.put(
        "self",
        new ActionLink(
            linkTo(methodOn(GetCustomerController.class).getAllCustomers(pageable))
                .toUri()
                .toString(),
            "GET"));

    links.put(
        "createCustomer",
        new ActionLink(linkTo(CreateCustomerController.class).toUri().toString(), "POST"));

    if (page.hasNext()) {
      String nextUrl =
          UriComponentsBuilder.fromUriString("http://localhost:8080/api/v1/customers")
              .queryParam("page", pageable.getPageNumber() + 1)
              .queryParam("size", pageable.getPageSize())
              .toUriString();

      links.put("next", new ActionLink(nextUrl, "GET"));
    }
    if (page.hasPrevious()) {
      String prevUrl =
          UriComponentsBuilder.fromUriString("http://localhost:8080/api/v1/customers")
              .queryParam("page", pageable.getPageNumber() - 1)
              .queryParam("size", pageable.getPageSize())
              .toUriString();

      links.put("previous", new ActionLink(prevUrl, "GET"));
    }

    response.put("_links", links);

    return response;
  }

  @GetMapping("/{id}")
  @ResponseStatus(HttpStatus.OK)
  public Map<String, Object> getCustomer(@PathVariable Long id)
      throws NotFoundException,
          InvalidNameException,
          InvalidIdException,
          InvalidCustomerIdException {

    CustomerPublicData customer = getCustomerUseCase.getCustomerById(id);

    ApiResponse<CustomerPublicData> body =
        new ApiResponse<>("Customer retrieved successfully", customer);

    Map<String, Object> response = new LinkedHashMap<>();
    response.put("data", body);

    Map<String, Object> links = new LinkedHashMap<>();

    links.put(
        "self",
        new ActionLink(
            linkTo(methodOn(GetCustomerController.class).getCustomer(id)).toUri().toString(),
            "GET"));

    links.put(
        "allCustomers",
        new ActionLink(
            linkTo(methodOn(GetCustomerController.class).getAllCustomers(null)).toUri().toString(),
            "GET"));

    response.put("_links", links);

    return response;
  }
}
