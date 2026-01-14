package com.marketplace.product_service.rest.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.marketplace.product_service.domain.model.Product;
import com.marketplace.product_service.domain.ports.in.FindAllProductsUseCase;
import com.marketplace.product_service.domain.ports.in.FindProductByIdUseCase;
import com.marketplace.product_service.rest.dto.ProductResponse;
import com.marketplace.product_service.rest.mapping.ProductMapper;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/products")
@RequiredArgsConstructor
public class ProductController {
    
    private final FindAllProductsUseCase findAllProductsUseCase;
    private final FindProductByIdUseCase findProductByIdUseCase;
    private final ProductMapper productMapper;

    @GetMapping
    public ResponseEntity<List<ProductResponse>> getAllProducts() {
        List<Product> products = findAllProductsUseCase.execute();
        return ResponseEntity.ok(productMapper.toResponseList(products));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductResponse> getProductById(@PathVariable Long id) {
        Product product = findProductByIdUseCase.execute(id);
        return ResponseEntity.ok(productMapper.toResponse(product));
    }
}
