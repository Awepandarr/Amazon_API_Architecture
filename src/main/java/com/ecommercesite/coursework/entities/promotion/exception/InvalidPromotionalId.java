package com.ecommercesite.coursework.entities.promotion.exception;

public class InvalidPromotionalId extends Exception {
  public InvalidPromotionalId(long id) {
    super(String.format("%d", id));
  }
}
