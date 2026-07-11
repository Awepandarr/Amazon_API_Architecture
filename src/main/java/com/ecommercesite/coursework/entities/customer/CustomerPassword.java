package com.ecommercesite.coursework.entities.customer;

import com.ecommercesite.coursework.entities.customer.exception.InvalidPasswordException;
import java.util.regex.Pattern;
import org.springframework.security.crypto.password.PasswordEncoder;

public class CustomerPassword {
  private static final Pattern PASSWORD_PATTERN =
          Pattern.compile("^(?=.*[A-Za-z])(?=.*\\d)[A-Za-z\\d@$!%*#?&]{8,50}$");
  private final String hashedPassword;
  private final boolean isAlreadyHashed;

  private static PasswordEncoder passwordEncoder;

  public CustomerPassword(String password) throws InvalidPasswordException {
    if (password == null || password.trim().isEmpty()) {
      throw new InvalidPasswordException("Password cannot be empty");
    }
    if (!PASSWORD_PATTERN.matcher(password).matches()) {
      throw new InvalidPasswordException(
              "Password must be 8-50 characters long and contain at least one letter and one number");
    }

    if (passwordEncoder == null) {
      throw new IllegalStateException(
              "Password encoder not initialized. Ensure PasswordService is properly configured.");
    }

    this.hashedPassword = passwordEncoder.encode(password);
    this.isAlreadyHashed = false;
  }

  private CustomerPassword(String hashedPassword, boolean isAlreadyHashed) {
    this.hashedPassword = hashedPassword;
    this.isAlreadyHashed = isAlreadyHashed;
  }

  public static CustomerPassword fromHash(String hashedPassword) throws InvalidPasswordException {
    if (hashedPassword == null || hashedPassword.trim().isEmpty()) {
      throw new InvalidPasswordException("Hashed Password cannot be empty");
    }
    return new CustomerPassword(hashedPassword, true);
  }


  public String getHashedPassword() {
    return hashedPassword;
  }

  // Manual setter method replacing @Setter
  public static void setPasswordEncoder(PasswordEncoder passwordEncoder) {
    CustomerPassword.passwordEncoder = passwordEncoder;
  }

  public boolean verify(String password) {
    if (password == null) {
      return false;
    }
    if (passwordEncoder == null) {
      throw new IllegalStateException("Password encoder not initialized");
    }
    return passwordEncoder.matches(password, this.hashedPassword);
  }

  public static boolean isValidPassword(String password) {
    return password != null && PASSWORD_PATTERN.matcher(password).matches();
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    CustomerPassword that = (CustomerPassword) o;
    return hashedPassword.equals(that.hashedPassword);
  }

  @Override
  public int hashCode() {
    return hashedPassword.hashCode();
  }

  @Override
  public String toString() {
    return "[PROTECTED]";
  }
}