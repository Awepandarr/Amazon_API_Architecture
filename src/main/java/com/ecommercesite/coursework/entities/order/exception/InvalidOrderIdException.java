package com.ecommercesite.coursework.entities.order.exception;

public class InvalidOrderIdException extends Exception {
  public InvalidOrderIdException(long id) {
    super(String.format("%d", id));
  }
}
