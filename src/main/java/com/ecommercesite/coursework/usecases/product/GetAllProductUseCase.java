package com.ecommercesite.coursework.usecases.product;

import com.ecommercesite.coursework.entities.product.Product;
import com.ecommercesite.coursework.entities.product.ProductGateway;
import com.ecommercesite.coursework.entities.product.exceptions.InvalidIdException;
import com.ecommercesite.coursework.entities.product.exceptions.InvalidNameException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public class GetAllProductUseCase {
  private final ProductGateway productGateway;

  public GetAllProductUseCase(ProductGateway productGateway) {
    this.productGateway = productGateway;
  }

  public ProductPublicData execute(Long id)
      throws NotFoundException, InvalidNameException, InvalidIdException {
    Product product = this.productGateway.findById(id).orElseThrow(() -> new NotFoundException(id));
    return new ProductPublicData(product);
  }

  public Page<ProductPublicData> execute(Pageable pageable) {
    return this.productGateway.findAll(pageable).map(ProductPublicData::new);
  }
}
