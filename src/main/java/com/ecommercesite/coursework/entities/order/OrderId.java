package com.ecommercesite.coursework.entities.order;

import com.ecommercesite.coursework.entities.order.exception.InvalidOrderIdException;
import java.util.Objects;

public class OrderId {
  private final long orderId;
  public static final OrderId NONE = new OrderId();

  private OrderId() {
    orderId = 0;
  }

  public OrderId(long orderId) throws InvalidOrderIdException {
    if (orderId < 0) {
      throw new InvalidOrderIdException(orderId);
    }
    this.orderId = orderId;
  }

  public long asLong() {
    return orderId;
  }

  public String asString() {
    return Long.toString(orderId);
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    OrderId that = (OrderId) o;
    return orderId == that.orderId;
  }

  public int hashCode() {
    return Objects.hash(orderId);
  }

  @Override
  public String toString() {
    return String.format("OrderId%d", orderId);
  }
}
