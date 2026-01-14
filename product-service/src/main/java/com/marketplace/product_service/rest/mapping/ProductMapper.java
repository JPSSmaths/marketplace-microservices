package com.marketplace.product_service.rest.mapping;

import java.util.List;

import org.mapstruct.Mapper;

import com.marketplace.product_service.domain.model.Product;
import com.marketplace.product_service.infraestructure.external.fakestore.dto.FakeStoreProductResponse;
import com.marketplace.product_service.rest.dto.ProductResponse;

@Mapper(componentModel = "spring")
public interface ProductMapper {
    Product toDomain(FakeStoreProductResponse fakeStoreProductResponse);
    List<Product> toDomainList(List<FakeStoreProductResponse> fakeStoreProductResponses);
    
    ProductResponse toResponse(Product product);
    List<ProductResponse> toResponseList(List<Product> products);
}
