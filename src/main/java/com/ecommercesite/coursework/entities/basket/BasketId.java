package com.ecommercesite.coursework.entities.basket;

import com.ecommercesite.coursework.entities.basket.exception.InavlidBasketIdException;
import java.util.Objects;
//BasketId
public class BasketId {
  private final long id;

  public static final BasketId NONE = new BasketId();

  private BasketId() {
    id = 0;
  }

  public BasketId(long id) throws InavlidBasketIdException {
    if (id <= 0) {
      throw new InavlidBasketIdException(id);
    }
    this.id = id;
  }

  public long asLong() {
    return id;
  }

  public String asString() {
    return Long.toString(id);
  }

  public boolean equals(Object o) {
    if (o == null || getClass() != o.getClass()) return false;
    BasketId basketId = (BasketId) o;
    return id == basketId.id;
  }

  @Override
  public int hashCode() {
    return Objects.hashCode(id);
  }

  @Override
  public String toString() {
    return String.format("basketCode:%d", id);
  }
}
