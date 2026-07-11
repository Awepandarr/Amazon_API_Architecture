package com.ecommercesite.coursework.usecases.customer;

public class CustomerNotFound extends RuntimeException {
  public CustomerNotFound(long id) {
    super(String.format("Customer %d not found", id));
  }
}
