package com.marketplace.product_service.domain.ports.in;

import org.springframework.stereotype.Component;

import com.marketplace.product_service.domain.exception.ProductNotFoundException;
import com.marketplace.product_service.domain.model.Product;
import com.marketplace.product_service.domain.ports.out.ProductRepository;

@Component
public class FindProductByIdUseCase {
    
    private final ProductRepository productRepository;

    public FindProductByIdUseCase(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public Product execute(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(id));
    }
}
