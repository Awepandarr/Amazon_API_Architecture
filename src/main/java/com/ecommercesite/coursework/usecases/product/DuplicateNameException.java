package com.ecommercesite.coursework.usecases.product;

import com.ecommercesite.coursework.entities.product.ProductName;

public class DuplicateNameException extends Exception {

  public DuplicateNameException(ProductName name) {
    super(String.format("Product name %s not unique", name));
  }
}
