package com.ecommercesite.coursework.infrastructure.gateway.customer;

import com.ecommercesite.coursework.entities.customer.Customer;
import com.ecommercesite.coursework.entities.customer.CustomerEmail;
import com.ecommercesite.coursework.entities.customer.CustomerGateway;
import com.ecommercesite.coursework.entities.customer.CustomerId;
import jakarta.transaction.Transactional;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

@Component
public class CustomerDatabaseGateway implements CustomerGateway {
  private final CustomerRepository customerRepository;

  public CustomerDatabaseGateway(CustomerRepository customerRepository) {
    this.customerRepository = customerRepository;
  }

  @Override
  @Transactional
  public Customer createCustomer(Customer customer) {
    CustomerSchema customerSchema = new CustomerSchema();

    customerSchema.setFirstName(customer.getCustomerName().getFirstName());
    customerSchema.setLastName(customer.getCustomerName().getLastName());
    customerSchema.setEmail(customer.getCustomerEmail().asString());

    // FIXED: Set the hashed password from the Customer entity
    // You need to add getHashedPassword() method to CustomerPassword if it doesn't exist
    customerSchema.setPassword(customer.getCustomerPassword().getHashedPassword());

    CustomerSchema savedCustomerSchema = customerRepository.save(customerSchema);
    return CustomerSchema.toCustomer(savedCustomerSchema);
  }

  @Override
  @Transactional
  public Optional<Customer> findById(CustomerId id) {
    try {
      Optional<CustomerSchema> schemaOptional = customerRepository.findById(id.asLong());
      return schemaOptional.map(CustomerSchema::toCustomer);
    } catch (Exception e) {
      return Optional.empty();
    }
  }

  @Override
  public boolean existsById(CustomerId customerId) {
    return customerRepository.existsById(customerId.asLong());
  }

  @Override
  public boolean existsByEmail(String email) {
    return customerRepository.existsByEmail(email);
  }

  @Override
  public boolean existById(CustomerId id) {
    return customerRepository.existsById(id.asLong());
  }

  @Transactional
  @Override
  public Optional<Customer> findByEmail(CustomerEmail email) {
    try {
      Optional<CustomerSchema> schemaOptional = customerRepository.findByEmail(email.asString());
      return schemaOptional.map(CustomerSchema::toCustomer);
    } catch (Exception e) {
      return Optional.empty();
    }
  }

  @Transactional
  @Override
  public List<Customer> findAll() {
    try {
      List<CustomerSchema> schemas = customerRepository.findAll();
      return schemas.stream().map(CustomerSchema::toCustomer).collect(Collectors.toList());
    } catch (Exception e) {
      return List.of();
    }
  }

  @Override
  @Transactional
  public Page<Customer> findAll(Pageable pageable) {
    try {
      Page<CustomerSchema> schemaPage = customerRepository.findAll(pageable);
      return schemaPage.map(CustomerSchema::toCustomer);
    } catch (Exception e) {
      // Consider logging the exception for debugging
      // Return empty page instead of null
      return Page.empty(pageable);
    }
  }

  @Transactional
  @Override
  public void deleteById(CustomerId id) {
    customerRepository.deleteById(id.asLong());
  }
}
