package com.ecommercesite.coursework.infrastructure.gateway.customer;

import com.ecommercesite.coursework.entities.customer.CustomerPassword;
import jakarta.annotation.PostConstruct;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class PasswordService {

  private final PasswordEncoder passwordEncoder;

  public PasswordService(PasswordEncoder passwordEncoder) {
    this.passwordEncoder = passwordEncoder;
  }

  @PostConstruct
  public void initializePasswordEncoder() {
    CustomerPassword.setPasswordEncoder(passwordEncoder);
    System.out.println("✅ Password encoder initialized successfully");
  }

  public PasswordEncoder getPasswordEncoder() {
    return passwordEncoder;
  }
}
