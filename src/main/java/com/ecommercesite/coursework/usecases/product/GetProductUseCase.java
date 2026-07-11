package com.ecommercesite.coursework.usecases.product;

import com.ecommercesite.coursework.entities.product.Product;
import com.ecommercesite.coursework.entities.product.ProductGateway;
import com.ecommercesite.coursework.entities.product.exceptions.InvalidIdException;
import com.ecommercesite.coursework.entities.product.exceptions.InvalidNameException;

public class GetProductUseCase {
  private final ProductGateway productGateway;

  public GetProductUseCase(ProductGateway productGateway) {
    this.productGateway = productGateway;
  }

  public ProductPublicData execute(Long id)
      throws NotFoundException, InvalidNameException, InvalidIdException {
    Product product = this.productGateway.findById(id).orElseThrow(() -> new NotFoundException(id));
    return new ProductPublicData(product);
  }
}
