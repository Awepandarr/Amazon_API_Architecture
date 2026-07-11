package com.ecommercesite.coursework.infrastructure.gateway.product;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class UniqueProductNameValidator implements ConstraintValidator<UniqueProductName, String> {
   private ProductRepository repository;

  @Override
  public boolean isValid(String name, ConstraintValidatorContext context) {
    if (repository != null) {
      Optional<ProductSchema> optional = repository.findByName(name);
      return optional.isEmpty();
    }

    return true;
  }
}
