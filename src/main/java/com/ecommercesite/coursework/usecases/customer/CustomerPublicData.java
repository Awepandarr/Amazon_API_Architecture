package com.ecommercesite.coursework.usecases.customer;

import com.ecommercesite.coursework.entities.customer.Customer;
import com.fasterxml.jackson.annotation.JsonProperty;

public record CustomerPublicData(
    @JsonProperty("customerId") long id,
    @JsonProperty("firstName") String firstName,
    @JsonProperty("lastName") String lastName,
    @JsonProperty("email") String email) {
  public CustomerPublicData(Customer customer) {
    this(
        customer.getCustomerId().asLong(),
        customer.getCustomerName().getFirstName(),
        customer.getCustomerName().getLastName(),
        customer.getCustomerEmail().asString());
  }
}
