package com.ecommercesite.coursework.infrastructure.controller.products;

import com.ecommercesite.coursework.entities.product.exceptions.InvalidNameException;
import com.ecommercesite.coursework.entities.product.exceptions.InvalidPriceException;
import com.ecommercesite.coursework.usecases.product.CreateProductUseCase;
import com.ecommercesite.coursework.usecases.product.DuplicateNameException;
import com.ecommercesite.coursework.usecases.product.ProductCreationData;
import com.ecommercesite.coursework.usecases.product.ProductPublicData;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1")
class CreateProductController {
  private final CreateProductUseCase createProductUseCase;

  public CreateProductController(CreateProductUseCase createProductUseCase) {
    this.createProductUseCase = createProductUseCase;
  }

  @PostMapping("/products")
  @ResponseStatus(HttpStatus.CREATED)
  public ProductPublicData createProduct(@Valid @RequestBody ProductCreationData newProduct)
      throws InvalidNameException, DuplicateNameException, InvalidPriceException {
    return createProductUseCase.execute(newProduct);
  }
  ;
}
