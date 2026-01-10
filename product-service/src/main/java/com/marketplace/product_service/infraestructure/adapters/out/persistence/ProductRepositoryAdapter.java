package com.marketplace.product_service.infraestructure.adapters.out.persistence;

import org.springframework.stereotype.Component;

import com.marketplace.product_service.domain.ports.ProductRepository;
import com.marketplace.product_service.infraestructure.persistence.repository.ProductJpaRepository;

@Component
public class ProductRepositoryAdapter implements ProductRepository {
    
    private final ProductJpaRepository productJpaRepository;

    public ProductRepositoryAdapter(ProductJpaRepository productJpaRepository) {
        this.productJpaRepository = productJpaRepository;
    }
}
