package com.ecommercesite.coursework.usecases.customer;

import com.ecommercesite.coursework.entities.customer.Customer;
import com.ecommercesite.coursework.entities.customer.CustomerGateway;
import com.ecommercesite.coursework.entities.customer.CustomerId;
import com.ecommercesite.coursework.entities.customer.exception.InvalidCustomerIdException;
import com.ecommercesite.coursework.entities.product.exceptions.InvalidIdException;
import com.ecommercesite.coursework.entities.product.exceptions.InvalidNameException;
import com.ecommercesite.coursework.usecases.product.NotFoundException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

// Corrected Use Case Class
public class GetAllCustomers {
  private final CustomerGateway customerGateway;

  // Fixed constructor name to match class name
  public GetAllCustomers(CustomerGateway customerGateway) {
    this.customerGateway = customerGateway;
  }

  // Method to get a single customer by ID
  public CustomerPublicData execute(Long id)
      throws NotFoundException,
          InvalidNameException,
          InvalidIdException,
          InvalidCustomerIdException {
    // Fixed: Using Long id instead of CustomerId - this should probably be CustomerId
    Customer customer =
        this.customerGateway
            .findById(new CustomerId(id)) // Assuming CustomerId constructor takes Long
            .orElseThrow(() -> new NotFoundException(id));
    return new CustomerPublicData(customer);
  }

  // Method to get paginated customers
  public Page<CustomerPublicData> execute(Pageable pageable) {
    // Fixed: Changed ProductPublicData to CustomerPublicData
    return this.customerGateway.findAll(pageable).map(CustomerPublicData::new);
  }
}
