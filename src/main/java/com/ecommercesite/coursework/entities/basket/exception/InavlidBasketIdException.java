package com.ecommercesite.coursework.entities.basket.exception;

public class InavlidBasketIdException extends Exception {
  public InavlidBasketIdException(long id) {
    super(String.format("%d", id));
  }
}
