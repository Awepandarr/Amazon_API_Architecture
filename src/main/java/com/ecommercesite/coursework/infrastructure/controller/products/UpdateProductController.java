package com.ecommercesite.coursework.infrastructure.controller.products;

import com.ecommercesite.coursework.entities.product.exceptions.InvalidNameException;
import com.ecommercesite.coursework.entities.product.exceptions.InvalidPriceException;
import com.ecommercesite.coursework.usecases.product.*;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1")
public class UpdateProductController {
  private final UpdateProductUseCase updateProductUseCase;

  public UpdateProductController(UpdateProductUseCase updateProductUseCase) {
    this.updateProductUseCase = updateProductUseCase;
  }

  @PutMapping("/products/{productId}")
  @ResponseStatus(HttpStatus.CREATED)
  public ProductPublicData update(
      @PathVariable Long productId, @Valid @RequestBody ProductUpdateData updateData)
      throws InvalidNameException, DuplicateNameException, InvalidPriceException {
    return updateProductUseCase.execute(productId, updateData);
  }
}
