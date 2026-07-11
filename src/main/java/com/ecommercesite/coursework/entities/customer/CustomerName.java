package com.ecommercesite.coursework.entities.customer;

import com.ecommercesite.coursework.entities.customer.exception.InvalidCustomerNameException;

import java.util.Objects;

public class CustomerName {
  private final String firstName;
  private final String lastName;
  public static final CustomerName NONE = new CustomerName();

  public CustomerName() {
    this.firstName = "";
    this.lastName = "";
  }

  public CustomerName(String firstName, String lastName) throws InvalidCustomerNameException {
    if (firstName.isBlank()) {
      throw new InvalidCustomerNameException("Firstname cannot be empty");
    }
    if (lastName.isBlank()) {
      throw new InvalidCustomerNameException("Lastname cannot be empty");
    }
    this.firstName = firstName;
    this.lastName = lastName;
  }

  // Manual getter methods replacing @Getter
  public String getFirstName() {
    return firstName;
  }

  public String getLastName() {
    return lastName;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    CustomerName that = (CustomerName) o;
    return Objects.equals(firstName, that.firstName) && Objects.equals(lastName, that.lastName);
  }

  @Override
  public int hashCode() {
    return Objects.hash(firstName, lastName);
  }

  @Override
  public String toString() {
    return String.format("customerName:%s %s", firstName, lastName);
  }
}