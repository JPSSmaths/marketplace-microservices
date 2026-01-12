package com.marketplace.product_service.domain.ports;

import java.util.List;

import com.marketplace.product_service.domain.model.Product;

public interface ProductRepository {
    List<Product> findAll();
    Product findById(Long id);
}
