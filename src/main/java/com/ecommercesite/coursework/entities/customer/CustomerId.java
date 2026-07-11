package com.ecommercesite.coursework.entities.customer;

import com.ecommercesite.coursework.entities.customer.exception.InvalidCustomerIdException;
import java.util.Objects;
//Customer Id
public class CustomerId {
  private final long customerId;
  public static final CustomerId NONE = new CustomerId();

  public CustomerId() {
    customerId = 0;
  }

  public CustomerId(long customerId) throws InvalidCustomerIdException {
    if (customerId < 0) {
      throw new InvalidCustomerIdException(customerId);
    }
    this.customerId = customerId;
  }

  public long asLong() {
    return customerId;
  }

  public String asString() {
    return Long.toString(customerId);
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    CustomerId that = (CustomerId) o;
    return customerId == that.customerId;
  }

  public int hashCode() {
    return Objects.hash(customerId);
  }

  @Override
  public String toString() {
    return String.format("customerId:%d", customerId);
  }
}
