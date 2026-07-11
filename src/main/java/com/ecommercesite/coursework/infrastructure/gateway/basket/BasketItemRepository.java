package com.ecommercesite.coursework.infrastructure.gateway.basket;

import jakarta.transaction.Transactional;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface BasketItemRepository extends JpaRepository<BasketItemSchema, Long> {

  List<BasketItemSchema> findByBasketId(long basketId);

  @Query(
      "SELECT bi FROM BasketItemSchema bi WHERE bi.basket.id = :basketId AND bi.product.id = :productId")
  Optional<BasketItemSchema> findByBasketIdAndProductId(
      @Param("basketId") long basketId, @Param("productId") long productId);

  @Modifying
  @Transactional
  @Query(
      "DELETE FROM BasketItemSchema bi WHERE bi.basket.id = :basketId AND bi.product.id = :productId")
  void deleteByBasketIdAndProductId(
      @Param("basketId") long basketId, @Param("productId") long productId);

  @Modifying
  @Transactional
  @Query("DELETE FROM BasketItemSchema bi WHERE bi.basket.id = :basketId")
  void deleteByBasketId(@Param("basketId") long basketId);

  @Query("SELECT SUM(bi.quantity) FROM BasketItemSchema bi WHERE bi.basket.id = :basketId")
  Integer getTotalQuantityByBasketId(@Param("basketId") long basketId);

  @Query("SELECT COUNT(bi) FROM BasketItemSchema bi WHERE bi.basket.id = :basketId")
  Integer getItemCountByBasketId(@Param("basketId") long basketId);
}
