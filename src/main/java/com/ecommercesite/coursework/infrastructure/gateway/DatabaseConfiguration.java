package com.ecommercesite.coursework.infrastructure.gateway;

import com.ecommercesite.coursework.entities.basket.BasketGateway;
import com.ecommercesite.coursework.entities.customer.CustomerGateway;
import com.ecommercesite.coursework.entities.order.OrderGateway;
import com.ecommercesite.coursework.entities.payment.PaymentGateway;
import com.ecommercesite.coursework.entities.product.ProductGateway;
import com.ecommercesite.coursework.infrastructure.gateway.basket.BasketDatabaseGateway;
import com.ecommercesite.coursework.infrastructure.gateway.basket.BasketItemRepository;
import com.ecommercesite.coursework.infrastructure.gateway.basket.BasketRepository;
import com.ecommercesite.coursework.infrastructure.gateway.customer.CustomerDatabaseGateway;
import com.ecommercesite.coursework.infrastructure.gateway.customer.CustomerRepository;
import com.ecommercesite.coursework.infrastructure.gateway.order.OrderDatabaseGateway;
import com.ecommercesite.coursework.infrastructure.gateway.order.OrderRepository;
import com.ecommercesite.coursework.infrastructure.gateway.payment.PaymentService;
import com.ecommercesite.coursework.infrastructure.gateway.product.ProductDatabaseGateway;
import com.ecommercesite.coursework.infrastructure.gateway.product.ProductRepository;
import com.ecommercesite.coursework.usecases.basket.CreateBasketUseCase;
import com.ecommercesite.coursework.usecases.basket.DeleteBasketUseCase;
import com.ecommercesite.coursework.usecases.basket.GetBasketUseCase;
import com.ecommercesite.coursework.usecases.basket.UpdateBasketUseCase;
import com.ecommercesite.coursework.usecases.customer.CreateCustomerUseCase;
import com.ecommercesite.coursework.usecases.customer.GetAllCustomers;
import com.ecommercesite.coursework.usecases.customer.GetCustomerUseCase;
import com.ecommercesite.coursework.usecases.orders.GetOrdersUseCase;
import com.ecommercesite.coursework.usecases.orders.PurchaseUseCase;
import com.ecommercesite.coursework.usecases.product.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class DatabaseConfiguration {


  @Bean
  public ProductGateway productGateway(ProductRepository productRepository) {
    return new ProductDatabaseGateway(productRepository);
  }

  @Bean
  public CustomerGateway customerGateway(CustomerRepository customerRepository) {
    return new CustomerDatabaseGateway(customerRepository);
  }

  @Bean
  public BasketGateway basketGateway(
      BasketRepository basketRepository,
      BasketItemRepository basketItemRepository,
      ProductRepository productRepository) {
    return new BasketDatabaseGateway(basketRepository, basketItemRepository, productRepository);
  }

  @Bean
  public OrderGateway orderGateway(
      OrderRepository orderRepository, ProductRepository productRepository) {
    return new OrderDatabaseGateway(orderRepository, productRepository);
  }

  @Bean
  public PaymentGateway paymentGateway() {
    return new PaymentService();
  }


  @Bean
  public CreateProductUseCase createProductUseCase(ProductGateway productGateway) {
    return new CreateProductUseCase(productGateway);
  }

  @Bean
  public GetProductUseCase getProductUseCase(ProductGateway productGateway) {
    return new GetProductUseCase(productGateway);
  }

  @Bean
  public GetAllProductUseCase getAllProductUseCase(ProductGateway productGateway) {
    return new GetAllProductUseCase(productGateway);
  }

  @Bean
  public SearchProductUseCase searchProductUseCase(ProductGateway productGateway) {
    return new SearchProductUseCase(productGateway);
  }

  @Bean
  public UpdateProductUseCase updateProductUseCase(ProductGateway productGateway) {
    return new UpdateProductUseCase(productGateway);
  }


  @Bean
  public CreateCustomerUseCase createCustomerUseCase(CustomerGateway customerGateway) {
    return new CreateCustomerUseCase(customerGateway);
  }

  @Bean
  public GetCustomerUseCase getCustomerUseCase(CustomerGateway customerGateway) {
    return new GetCustomerUseCase(customerGateway);
  }

  @Bean
  public GetAllCustomers getAllCustomers(CustomerGateway customerGateway) {
    return new GetAllCustomers(customerGateway);
  }

  // =================== BASKET USE CASES ===================

  @Bean
  public CreateBasketUseCase createBasketUseCase(
      BasketGateway basketGateway, CustomerGateway customerGateway, ProductGateway productGateway) {
    return new CreateBasketUseCase(basketGateway, customerGateway, productGateway);
  }

  @Bean
  public GetBasketUseCase getBasketUseCase(
      BasketGateway basketGateway, CustomerGateway customerGateway, ProductGateway productGateway) {
    return new GetBasketUseCase(basketGateway, customerGateway, productGateway);
  }

  @Bean
  public UpdateBasketUseCase updateBasketUseCase(
      BasketGateway basketGateway, CustomerGateway customerGateway, ProductGateway productGateway) {
    return new UpdateBasketUseCase(basketGateway, customerGateway, productGateway);
  }

  @Bean
  public DeleteBasketUseCase deleteBasketUseCase(
      BasketGateway basketGateway, CustomerGateway customerGateway, ProductGateway productGateway) {
    return new DeleteBasketUseCase(basketGateway, customerGateway, productGateway);
  }

  @Bean
  public PasswordEncoder passwordEncoder() {
    return new BCryptPasswordEncoder();
  }

  @Bean
  public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
    http

        .csrf(csrf -> csrf.disable())


        .authorizeHttpRequests(authz -> authz.anyRequest().permitAll())

        .formLogin(form -> form.disable())

        .httpBasic(basic -> basic.disable());

    return http.build();
  }


  @Bean
  public GetOrdersUseCase getOrdersUseCase(OrderGateway orderGateway) {
    return new GetOrdersUseCase(orderGateway);
  }

  @Bean
  public PurchaseUseCase purchaseUseCase(
      BasketGateway basketGateway, OrderGateway orderGateway, PaymentGateway paymentGateway) {
    return new PurchaseUseCase(basketGateway, orderGateway, paymentGateway);
  }
}
