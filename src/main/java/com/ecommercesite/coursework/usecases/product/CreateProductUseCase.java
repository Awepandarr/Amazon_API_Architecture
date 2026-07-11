package com.ecommercesite.coursework.usecases.product;

import com.ecommercesite.coursework.entities.product.Product;
import com.ecommercesite.coursework.entities.product.ProductGateway;
import com.ecommercesite.coursework.entities.product.ProductName;
import com.ecommercesite.coursework.entities.product.ProductPrice;
import com.ecommercesite.coursework.entities.product.exceptions.InvalidNameException;
import com.ecommercesite.coursework.entities.product.exceptions.InvalidPriceException;

public class CreateProductUseCase {

  private final ProductGateway productGateway;

  public CreateProductUseCase(ProductGateway productGateway) {
    this.productGateway = productGateway;
  }

  public ProductPublicData execute(ProductCreationData newProduct)
      throws InvalidNameException, DuplicateNameException, InvalidPriceException {

    Product product =
        new Product(new ProductName(newProduct.name()), new ProductPrice(newProduct.price()));

    if (this.productGateway.checkName(product.getName())) {
      throw new DuplicateNameException(product.getName());
    }

    return new ProductPublicData(this.productGateway.create(product));
  }
}
