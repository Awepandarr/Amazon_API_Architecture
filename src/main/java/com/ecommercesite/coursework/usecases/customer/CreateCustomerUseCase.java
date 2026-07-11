package com.ecommercesite.coursework.usecases.customer;

import com.ecommercesite.coursework.entities.customer.*;
import com.ecommercesite.coursework.entities.customer.exception.InvalidCustomerEmailException;
import com.ecommercesite.coursework.entities.customer.exception.InvalidCustomerNameException;
import com.ecommercesite.coursework.entities.customer.exception.InvalidPasswordException;
import jakarta.transaction.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class CreateCustomerUseCase {
  private static final Logger logger = LoggerFactory.getLogger(CreateCustomerUseCase.class);

  private final CustomerGateway customerGateway;

  public CreateCustomerUseCase(CustomerGateway customerGateway) {
    this.customerGateway = customerGateway;
  }

  @Transactional
  public CustomerPublicData execute(CustomerCreationData customerCreationData)
      throws InvalidCustomerEmailException,
          DuplicateEmailException,
          InvalidPasswordException,
          InvalidCustomerNameException {

    if (customerGateway.existsByEmail(customerCreationData.getEmail())) {
      logger.warn(
          "Attempt to create customer with duplicate email: {}", customerCreationData.getEmail());
      throw new DuplicateEmailException(customerCreationData.getEmail());
    }

    // Create domain objects
    CustomerName customerName =
        new CustomerName(customerCreationData.getFirstName(), customerCreationData.getLastName());
    CustomerEmail customerEmail = new CustomerEmail(customerCreationData.getEmail());
    CustomerPassword customerPassword = new CustomerPassword(customerCreationData.getPassword());

    // Create customer entity
    Customer customer = new Customer(customerName, customerEmail, customerPassword);

    // Save customer
    Customer createdCustomer = customerGateway.createCustomer(customer);

    logger.info("Successfully created customer with email: {}", customerCreationData.getEmail());
    return new CustomerPublicData(createdCustomer);
  }
}
