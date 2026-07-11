package com.ecommercesite.coursework.infrastructure.controller.products;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

import com.ecommercesite.coursework.entities.product.exceptions.InvalidIdException;
import com.ecommercesite.coursework.entities.product.exceptions.InvalidNameException;
import com.ecommercesite.coursework.entities.product.exceptions.InvalidPriceException;
import com.ecommercesite.coursework.infrastructure.controller.ActionLink;
import com.ecommercesite.coursework.infrastructure.controller.ApiResponse;
import com.ecommercesite.coursework.usecases.product.GetAllProductUseCase;
import com.ecommercesite.coursework.usecases.product.NotFoundException;
import com.ecommercesite.coursework.usecases.product.ProductPublicData;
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
@RequestMapping("/api/v1/products") // Fixed: Added leading slash
class GetProductController {
  private final GetAllProductUseCase getAllProductUseCase;

  public GetProductController(GetAllProductUseCase getAllProductUseCase) {
    this.getAllProductUseCase = getAllProductUseCase;
  }

  @GetMapping
  @ResponseStatus(HttpStatus.OK)
  public Map<String, Object> getAllProducts(@PageableDefault(size = 10) Pageable pageable) {
    // Get the paginated products using the use case
    Page<ProductPublicData> page = getAllProductUseCase.execute(pageable);

    // Create the API response body
    ApiResponse<List<ProductPublicData>> body =
        new ApiResponse<>("Product retrieved successfully", page.getContent());

    // Create the response map
    Map<String, Object> response = new LinkedHashMap<>();
    response.put("data", body);

    Map<String, Object> links = new LinkedHashMap<>();

    links.put(
        "self",
        new ActionLink(
            linkTo(methodOn(GetProductController.class).getAllProducts(pageable))
                .toUri()
                .toString(),
            "GET"));

    links.put(
        "createProducts",
        new ActionLink(linkTo(CreateProductController.class).toUri().toString(), "POST"));

    if (page.hasNext()) {
      String nextUrl =
          UriComponentsBuilder.fromUriString("http://localhost:8080/api/v1/products")
              .queryParam("page", pageable.getPageNumber() + 1)
              .queryParam("size", pageable.getPageSize())
              .toUriString();

      links.put("next", new ActionLink(nextUrl, "GET"));
    }

    if (page.hasPrevious()) {
      String prevUrl =
          UriComponentsBuilder.fromUriString("http://localhost:8080/api/v1/products")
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
  public Map<String, Object> getProduct(@PathVariable Long id)
      throws NotFoundException, InvalidNameException, InvalidIdException, InvalidPriceException {

    ProductPublicData product = getAllProductUseCase.execute(id);

    ApiResponse<ProductPublicData> body =
        new ApiResponse<>("Product retrieved successfully", product);

    Map<String, Object> response = new LinkedHashMap<>();
    response.put("data", body);

    Map<String, Object> links = new LinkedHashMap<>();

    links.put(
        "self",
        new ActionLink(
            linkTo(methodOn(GetProductController.class).getProduct(id)).toUri().toString(), "GET"));

    links.put(
        "allProducts",
        new ActionLink(
            linkTo(methodOn(GetProductController.class).getAllProducts(null)).toUri().toString(),
            "GET"));

    response.put("_links", links);

    return response;
  }
}
