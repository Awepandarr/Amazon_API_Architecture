package com.ecommercesite.coursework.usecases.product;

import com.ecommercesite.coursework.entities.product.ProductGateway;
import com.ecommercesite.coursework.entities.product.exceptions.InvalidIdException;
import com.ecommercesite.coursework.entities.product.exceptions.InvalidNameException;
import java.util.List;
import org.springframework.data.domain.Pageable;

public class SearchProductUseCase {
  private final ProductGateway productGateway;

  public SearchProductUseCase(ProductGateway productGateway) {
    this.productGateway = productGateway;
  }

  public List<ProductPublicData> execute() throws InvalidNameException, InvalidIdException {
    return this.productGateway.findAll(Pageable.unpaged()).stream()
        .map(ProductPublicData::new)
        .toList();
  }
}
