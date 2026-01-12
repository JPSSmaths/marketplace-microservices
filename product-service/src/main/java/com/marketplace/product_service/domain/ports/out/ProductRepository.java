package com.marketplace.product_service.domain.ports.out;

import java.util.List;
import java.util.Optional;

import com.marketplace.product_service.domain.model.Product;

public interface ProductRepository {
    List<Product> findAll();
    Optional<Product> findById(Long id);
}
