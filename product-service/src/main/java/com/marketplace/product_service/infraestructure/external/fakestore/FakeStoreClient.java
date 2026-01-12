package com.marketplace.product_service.infraestructure.external.fakestore;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.marketplace.product_service.infraestructure.external.fakestore.dto.FakeStoreProductResponse;

@FeignClient(name = "fake-store-client", url = "https://fakestoreapi.com")
public interface FakeStoreClient {
    
    @GetMapping("/products")
    public List<FakeStoreProductResponse> getAllProducts();

    @GetMapping("/products/{id}")
    public FakeStoreProductResponse getProductById(@PathVariable("id") Long id);
}
