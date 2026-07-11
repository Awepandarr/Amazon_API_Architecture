package com.ecommercesite.coursework.infrastructure.controller.customer;

import com.ecommercesite.coursework.entities.customer.exception.InvalidCustomerEmailException;
import com.ecommercesite.coursework.entities.customer.exception.InvalidCustomerNameException;
import com.ecommercesite.coursework.entities.customer.exception.InvalidPasswordException;
import com.ecommercesite.coursework.usecases.customer.CreateCustomerUseCase;
import com.ecommercesite.coursework.usecases.customer.CustomerCreationData;
import com.ecommercesite.coursework.usecases.customer.CustomerPublicData;
import com.ecommercesite.coursework.usecases.customer.DuplicateEmailException;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/customers")
public class CreateCustomerController {

  private final CreateCustomerUseCase createCustomerUseCase;

  public CreateCustomerController(CreateCustomerUseCase createCustomerUseCase) {
    this.createCustomerUseCase = createCustomerUseCase;
  }

  @PostMapping
  @ResponseStatus(HttpStatus.CREATED)
  public CustomerPublicData createCustomer(@Valid @RequestBody CustomerCreationData newCustomer)
      throws InvalidCustomerEmailException,
          DuplicateEmailException,
          InvalidCustomerNameException,
          InvalidPasswordException {
    return createCustomerUseCase.execute(newCustomer);
  }
}
