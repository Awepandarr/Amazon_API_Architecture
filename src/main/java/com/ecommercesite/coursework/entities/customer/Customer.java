package com.ecommercesite.coursework.entities.customer;

import java.util.Objects;

//Customer
public class Customer {
  private final CustomerId customerId;
  private final CustomerName customerName;
  private final CustomerEmail customerEmail;
  private final CustomerPassword customerPassword;

  public Customer(CustomerName name, CustomerEmail email, CustomerPassword password) {
    this.customerId = CustomerId.NONE;
    this.customerName = Objects.requireNonNull(name, "Customer name cannot be null");
    this.customerEmail = Objects.requireNonNull(email, "Customer email cannot be null");
    this.customerPassword = Objects.requireNonNull(password, "Customer password cannot be null");
  }

  public Customer(
          CustomerId customerId,
          CustomerName customerName,
          CustomerEmail email,
          CustomerPassword password) {
    this.customerId = customerId;
    this.customerName = customerName;
    this.customerEmail = email;
    this.customerPassword = password;
  }

  // Manual getter methods replacing @Getter
  public CustomerId getCustomerId() {
    return customerId;
  }

  public CustomerName getCustomerName() {
    return customerName;
  }

  public CustomerEmail getCustomerEmail() {
    return customerEmail;
  }

  public CustomerPassword getCustomerPassword() {
    return customerPassword;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    Customer customer = (Customer) o;
    return Objects.equals(customerId, customer.customerId)
            && Objects.equals(customerEmail, customer.customerEmail)
            && Objects.equals(customerName, customer.customerName)
            && Objects.equals(customerPassword, customer.customerPassword);
  }

  @Override
  public int hashCode() {
    return Objects.hash(customerId, customerName, customerEmail, customerPassword);
  }

  @Override
  public String toString() {
    return String.format(
            "Customer{id=%s, name=%s, email=%s}", customerId, customerName, customerEmail);
  }
}