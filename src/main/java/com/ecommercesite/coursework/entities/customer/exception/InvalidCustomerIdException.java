package com.ecommercesite.coursework.entities.customer.exception;

public class InvalidCustomerIdException extends Exception {
  public InvalidCustomerIdException(Long id) {
    super(String.format("%d", id));
  }
}
