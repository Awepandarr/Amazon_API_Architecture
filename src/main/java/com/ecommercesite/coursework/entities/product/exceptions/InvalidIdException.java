package com.ecommercesite.coursework.entities.product.exceptions;

public class InvalidIdException extends Exception {
  public InvalidIdException(long id) {
    super(String.format("%d", id));
  }
}
