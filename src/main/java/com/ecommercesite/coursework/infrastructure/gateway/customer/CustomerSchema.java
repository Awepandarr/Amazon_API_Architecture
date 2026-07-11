package com.ecommercesite.coursework.infrastructure.gateway.customer;

import com.ecommercesite.coursework.entities.customer.*;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.time.LocalDateTime;


@Entity
@Table(name = "Customers")
class CustomerSchema {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private long id;

  
  @NotBlank(message = "First name cannot be empty")
  @Size(max = 50, message = "First name cannot exceed 50 characters")
  @Column(name = "first_name", nullable = false, length = 50)
  private String firstName;

  @NotBlank(message = "Last name cannot be empty")
  @Size(max = 50, message = "Last name cannot exceed 50 characters")
  @Column(name = "last_name", nullable = false, length = 50)
  private String lastName;

  @NotBlank(message = "Email cannot be empty")
  @Email(message = "Email should be valid")
  @Size(max = 50, message = "Email cannot exceed 50 characters")
  @Column(nullable = false, length = 50)
  private String email;

  @NotBlank(message = "Password cannot be empty")
  @Size(min = 1, message = "Password cannot be empty") // Just check it's not empty
  private String password;

  @Column(nullable = false)
  private LocalDateTime createdAt;

  @Column(nullable = false)
  private LocalDateTime updatedAt;


  public long getId() {
    return id;
  }

  public void setId(long id) {
    this.id = id;
  }

  public String getFirstName() {
    return firstName;
  }

  public void setFirstName(String firstName) {
    this.firstName = firstName;
  }

  public String getLastName() {
    return lastName;
  }

  public void setLastName(String lastName) {
    this.lastName = lastName;
  }

  public String getEmail() {
    return email;
  }

  public void setEmail(String email) {
    this.email = email;
  }

  public String getPassword() {
    return password;
  }

  public void setPassword(String password) {
    this.password = password;
  }

  public LocalDateTime getCreatedAt() {
    return createdAt;
  }

  public void setCreatedAt(LocalDateTime createdAt) {
    this.createdAt = createdAt;
  }

  public LocalDateTime getUpdatedAt() {
    return updatedAt;
  }

  public void setUpdatedAt(LocalDateTime updatedAt) {
    this.updatedAt = updatedAt;
  }

  public static Customer toCustomer(CustomerSchema savedCustomerSchema) {
    try {
      CustomerId customerId = new CustomerId(savedCustomerSchema.getId());
      CustomerName customerName =
              new CustomerName(savedCustomerSchema.getFirstName(), savedCustomerSchema.getLastName());
      CustomerEmail customerEmail = new CustomerEmail(savedCustomerSchema.getEmail());
      CustomerPassword customerPassword =
              CustomerPassword.fromHash(savedCustomerSchema.getPassword());

      return new Customer(customerId, customerName, customerEmail, customerPassword);

    } catch (Exception e) {
      throw new RuntimeException("Failed to convert CustomerSchema to Customer", e);
    }
  }

  @PrePersist
  protected void onCreate() {
    LocalDateTime now = LocalDateTime.now();
    this.createdAt = now;
    this.updatedAt = now;
  }

  @PreUpdate
  protected void onUpdate() {
    this.updatedAt = LocalDateTime.now();
  }

  @Override
  public String toString() {
    return "CustomerSchema{"
            + "id="
            + id
            + ", firstName='"
            + firstName
            + '\''
            + ", lastName='"
            + lastName
            + '\''
            + ", email='"
            + email
            + '\''
            + ", createdAt="
            + createdAt
            + ", updatedAt="
            + updatedAt
            + '}';
  }
}