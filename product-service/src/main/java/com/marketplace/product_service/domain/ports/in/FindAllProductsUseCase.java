package com.marketplace.product_service.domain.ports.in;

import java.util.List;

import org.springframework.stereotype.Component;

import com.marketplace.product_service.domain.model.Product;
import com.marketplace.product_service.domain.ports.out.ProductRepository;

@Component
public class FindAllProductsUseCase {
    
    private final ProductRepository productRepository;

    public FindAllProductsUseCase(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<Product> execute() {
        return productRepository.findAll();
    }
}
