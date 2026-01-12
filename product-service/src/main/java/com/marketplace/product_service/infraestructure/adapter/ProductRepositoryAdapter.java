package com.marketplace.product_service.infraestructure.adapter;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Component;

import com.marketplace.product_service.domain.model.Product;
import com.marketplace.product_service.domain.ports.out.ProductRepository;
import com.marketplace.product_service.infraestructure.external.fakestore.FakeStoreClient;
import com.marketplace.product_service.rest.mapping.ProductMapper;

@Component
public class ProductRepositoryAdapter implements ProductRepository {

    private final FakeStoreClient fakeStoreClient;

    private final ProductMapper productMapper;

    public ProductRepositoryAdapter(FakeStoreClient fakeStoreClient, ProductMapper productMapper) {
        this.fakeStoreClient = fakeStoreClient;
        this.productMapper = productMapper;
    }

    @Override
    public List<Product> findAll() {
        return this.productMapper.toDomainList(this.fakeStoreClient.getAllProducts());
    }

    @Override
    public Optional<Product> findById(Long id) {
        try {
            Product product = this.productMapper.toDomain(this.fakeStoreClient.getProductById(id));
            return Optional.of(product);
        } catch (Exception e) {
            return Optional.empty();
        }
    }
    
}
