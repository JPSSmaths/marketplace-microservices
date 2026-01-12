package com.marketplace.product_service.domain.exception;

public class ProductNotFoundException extends RuntimeException {
    
    public ProductNotFoundException(Long productId) {
        super("Product with ID " + productId + " not found.");
    }
    
}
