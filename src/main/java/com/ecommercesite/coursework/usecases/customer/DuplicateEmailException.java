package com.ecommercesite.coursework.usecases.customer;

public class DuplicateEmailException extends Throwable {
  public DuplicateEmailException(String email) {
    super(String.format("Email %s already exists", email));
  }
}
