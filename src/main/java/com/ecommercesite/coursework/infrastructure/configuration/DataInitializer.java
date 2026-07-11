package com.ecommercesite.coursework.infrastructure.configuration;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {
  private static final Logger logger = LoggerFactory.getLogger(DataInitializer.class);

  private final JdbcTemplate jdbcTemplate;

  public DataInitializer(JdbcTemplate jdbcTemplate) {
    this.jdbcTemplate = jdbcTemplate;
  }

  @Override
  public void run(String... args) throws Exception {
    try {
      createCustomer1234();
      logger.info("Customer 1234 setup completed");
    } catch (Exception e) {
      logger.error("Error setting up customer 1234: {}", e.getMessage(), e);
    }
  }

  private void createCustomer1234() {
    try {

      Integer count =
          jdbcTemplate.queryForObject(
              "SELECT COUNT(*) FROM customers WHERE id = 1234", Integer.class);

      if (count == 0) {

        jdbcTemplate.update(
            "INSERT INTO customers (id, first_name, last_name, email,password, created_at, updated_at) "
                + "VALUES (1234, 'Test', 'Customer', 'customer1234@example.com','Password@123', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP)");
        logger.info("✅ Created customer with ID 1234");
      } else {
        logger.info("ℹ️ Customer 1234 already exists");
      }
    } catch (Exception e) {
      logger.error("❌ Error creating customer 1234: {}", e.getMessage(), e);
    }
  }
}
