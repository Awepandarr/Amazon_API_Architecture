package com.ecommercesite.coursework.entities.customer;

import com.ecommercesite.coursework.entities.customer.exception.InvalidCustomerEmailException;
import java.util.regex.Pattern;

public class CustomerEmail {
  //Regex for email pattern
  private static final Pattern EMAIL_PATTERN =
      Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");
  private final String email;
  public static final CustomerEmail NONE = new CustomerEmail();

  public CustomerEmail() {
    this.email = "";
  }

  public CustomerEmail(String email) throws InvalidCustomerEmailException {
    if (email == null || email.isBlank()) {
      throw new InvalidCustomerEmailException("Email cannot be empty");
    }
    if (!EMAIL_PATTERN.matcher(email).matches()) {
      throw new InvalidCustomerEmailException("Email is not valid");
    }
    this.email = email;
  }

  public String asString() {
    return email;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    CustomerEmail that = (CustomerEmail) o;
    return email.equals(that.email);
  }

  @Override
  public int hashCode() {
    return email.hashCode();
  }

  @Override
  public String toString() {
    return String.format("customerEmail:%s", email);
  }
}
