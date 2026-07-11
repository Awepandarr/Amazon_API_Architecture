package com.ecommercesite.coursework.usecases.customer;

import com.ecommercesite.coursework.entities.customer.Customer;
import com.ecommercesite.coursework.entities.customer.CustomerGateway;
import com.ecommercesite.coursework.entities.customer.CustomerId;
import com.ecommercesite.coursework.entities.customer.exception.InvalidCustomerIdException;
import jakarta.transaction.Transactional;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class GetCustomerUseCase {
  private static final Logger logger = LoggerFactory.getLogger(GetCustomerUseCase.class);

  private final CustomerGateway customerGateway;

  public GetCustomerUseCase(CustomerGateway customerGateway) {
    this.customerGateway = customerGateway;
  }

  @Transactional
  public CustomerPublicData getCustomerById(long id)
      throws InvalidCustomerIdException, CustomerNotFound {
    CustomerId customerId = new CustomerId(id);
    Optional<Customer> customerOpt = customerGateway.findById(customerId);

    if (customerOpt.isEmpty()) {
      throw new CustomerNotFound(id);
    }

    return new CustomerPublicData(customerOpt.get());
  }

  @Transactional
  public List<CustomerPublicData> getAllCustomers() {
    List<Customer> customers = customerGateway.findAll();
    return customers.stream().map(CustomerPublicData::new).collect(Collectors.toList());
  }
}
