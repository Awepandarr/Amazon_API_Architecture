package com.ecommercesite.coursework.infrastructure.gateway.basket;

import com.ecommercesite.coursework.entities.basket.Basket;
import com.ecommercesite.coursework.entities.basket.BasketGateway;
import com.ecommercesite.coursework.entities.basket.BasketId;
import com.ecommercesite.coursework.entities.customer.CustomerId;
import com.ecommercesite.coursework.entities.promotion.Promotion;
import com.ecommercesite.coursework.infrastructure.gateway.product.ProductRepository;
import com.ecommercesite.coursework.infrastructure.gateway.product.ProductSchema;
import jakarta.transaction.Transactional;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

@Component
public class BasketDatabaseGateway implements BasketGateway {
  private final BasketRepository basketRepository;
  private final BasketItemRepository basketItemRepository;
  private final ProductRepository productRepository;

  public BasketDatabaseGateway(
          BasketRepository basketRepository,
          BasketItemRepository basketItemRepository,
          ProductRepository productRepository) {
    this.basketRepository = basketRepository;
    this.basketItemRepository = basketItemRepository;
    this.productRepository = productRepository;
  }

  @Override
  @Transactional
  public Basket createBasket(Basket basket) {
    try {
      BasketSchema schema;

      if (basket.getId() == BasketId.NONE) {
        // Create new basket
        schema = new BasketSchema();
        schema.setCustomerId(basket.getCustomerId().asLong());
        setPromotionCode(schema, basket);
        schema = basketRepository.save(schema);
        System.out.println("Created new basket with ID: " + schema.getId());
      } else {
        // Update existing basket
        schema =
                basketRepository
                        .findById(basket.getId().asLong())
                        .orElseThrow(
                                () -> new RuntimeException("Basket not found: " + basket.getId().asLong()));

        String currentPromotionCode = schema.getAppliedPromotionCode();
        String newPromotionCode = getPromotionCodeFromBasket(basket);

        // Update promotion code
        setPromotionCode(schema, basket);

        // Check if items actually changed before clearing and rebuilding
        if (shouldUpdateItems(schema, basket)) {
          System.out.println("Items changed, updating basket items for basket: " + schema.getId());

          // Clear existing items
          schema.getItems().clear();
          schema = basketRepository.save(schema); // Save to persist the cleared items

          // Add updated items
          addItemsToSchema(schema, basket);
        } else {
          System.out.println(
                  "Only promotion changed for basket: "
                          + schema.getId()
                          + " from '"
                          + currentPromotionCode
                          + "' to '"
                          + newPromotionCode
                          + "'");
        }
      }

      // For new baskets, add items
      if (basket.getId() == BasketId.NONE) {
        addItemsToSchema(schema, basket);
      }

      // Save the parent entity, which will cascade to save the items
      schema = basketRepository.save(schema);
      System.out.println("Saved basket with " + schema.getItems().size() + " item types");

      return BasketSchema.toBasket(schema);

    } catch (Exception e) {
      System.err.println("Error creating/updating basket: " + e.getMessage());
      e.printStackTrace();
      throw new RuntimeException("Failed to create/update basket", e);
    }
  }

  @Override
  @Transactional
  public Basket updateBasket(Basket basket) {
    // Delegate to createBasket since it handles both create and update
    return createBasket(basket);
  }

  @Override
  @Transactional
  public void deleteBasket(Basket basket) {
    if (basket.getId() != BasketId.NONE) {
      deleteById(basket.getId().asLong());
    }
  }
  // FIXED: Removed the extra "zz" characters that were causing syntax error

  @Override
  @Transactional
  public Optional<Basket> findById(Long id) {
    try {
      Optional<BasketSchema> schemaOpt = basketRepository.findById(id);
      if (schemaOpt.isEmpty()) {
        return Optional.empty();
      }

      BasketSchema schema = schemaOpt.get();
      System.out.println(
              "🔍 Loading basket " + id + " with " + schema.getItems().size() + " item types");

      return Optional.of(BasketSchema.toBasket(schema));

    } catch (Exception e) {
      System.err.println("Error loading basket: " + e.getMessage());
      e.printStackTrace();
      return Optional.empty();
    }
  }

  @Override
  public List<Basket> findAll() {
    try {
      List<BasketSchema> schemas = basketRepository.findAll();
      return schemas.stream().map(BasketSchema::toBasket).collect(Collectors.toList());
    } catch (Exception e) {
      System.err.println("Error finding all baskets: " + e.getMessage());
      return new ArrayList<>();
    }
  }

  @Override
  public List<Basket> findByCustomerId(CustomerId customerId) {
    try {
      List<BasketSchema> schemas = basketRepository.findByCustomerId(customerId.asLong());
      return schemas.stream().map(BasketSchema::toBasket).collect(Collectors.toList());
    } catch (Exception e) {
      System.err.println("Error finding baskets by customer ID: " + e.getMessage());
      return new ArrayList<>();
    }
  }

  @Override
  public List<Basket> findByCustomerId(CustomerId customerId, Pageable pageable) {
    try {
      Page<BasketSchema> schemaPage =
              basketRepository.findByCustomerId(customerId.asLong(), pageable);
      return schemaPage.getContent().stream()
              .map(BasketSchema::toBasket)
              .collect(Collectors.toList());
    } catch (Exception e) {
      System.err.println("Error finding baskets by customer ID with pagination: " + e.getMessage());
      return new ArrayList<>();
    }
  }

  @Override
  @Transactional
  public void deleteById(Long id) {
    basketRepository.deleteById(id);
  }

  @Override
  public boolean existsById(Long id) {
    return basketRepository.existsById(id);
  }

  @Override
  @Transactional
  public void clear(Long id) {
    // Clear items through the parent entity relationship
    BasketSchema schema =
            basketRepository
                    .findById(id)
                    .orElseThrow(() -> new RuntimeException("Basket not found: " + id));

    schema.getItems().clear();
    basketRepository.save(schema);
  }

  @Override
  public boolean isProductInAnyBasket(Long productId) {
    try {
      // Check if any basket contains this product
      List<BasketItemSchema> items = basketItemRepository.findAll();
      return items.stream().anyMatch(item -> item.getProduct().getId() == productId);
    } catch (Exception e) {
      System.err.println("Error checking if product is in any basket: " + e.getMessage());
      return false;
    }
  }

  private boolean shouldUpdateItems(BasketSchema schema, Basket basket) {
    Map<Long, Integer> schemaItems =
            schema.getItems().stream()
                    .collect(
                            Collectors.toMap(item -> item.getProduct().getId(), BasketItemSchema::getQuantity));

    Map<Long, Integer> basketItems =
            basket.getItems().stream()
                    .collect(
                            Collectors.groupingBy(
                                    product -> product.getId().asLong(),
                                    Collectors.collectingAndThen(Collectors.counting(), Long::intValue)));

    // Check if the maps are equal
    return !schemaItems.equals(basketItems);
  }

  private void addItemsToSchema(BasketSchema schema, Basket basket) {
    // Add items with proper quantity handling
    Map<Long, Integer> productQuantities =
            basket.getItems().stream()
                    .collect(
                            Collectors.groupingBy(
                                    product -> product.getId().asLong(),
                                    Collectors.collectingAndThen(Collectors.counting(), Long::intValue)));

    for (Map.Entry<Long, Integer> entry : productQuantities.entrySet()) {
      Long productId = entry.getKey();
      Integer quantity = entry.getValue();

      ProductSchema productSchema =
              productRepository
                      .findById(productId)
                      .orElseThrow(() -> new RuntimeException("Product not found: " + productId));

      BasketItemSchema item = new BasketItemSchema(schema, productSchema, quantity);
      schema.getItems().add(item);
      System.out.println("Added product " + productId + " with quantity " + quantity);
    }
  }

  private String getPromotionCodeFromBasket(Basket basket) {
    if (basket.getPromotionalCode() != null && basket.getPromotionalCode() != Promotion.NONE) {
      return basket.getPromotionalCode().getPromotionalCode().asString();
    }
    return null;
  }

  private void setPromotionCode(BasketSchema schema, Basket basket) {
    if (basket.getPromotionalCode() != null && basket.getPromotionalCode() != Promotion.NONE) {
      schema.setAppliedPromotionCode(basket.getPromotionalCode().getPromotionalCode().asString());
    } else {
      schema.setAppliedPromotionCode(null);
    }
  }
}