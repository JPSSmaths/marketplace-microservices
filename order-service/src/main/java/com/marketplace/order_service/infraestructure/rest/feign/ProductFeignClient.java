package com.marketplace.order_service.infraestructure.rest.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.marketplace.order_service.infraestructure.rest.dto.ProductResponse;

@FeignClient(name = "product-service")
public interface ProductFeignClient {
    
    @GetMapping("/products/{productId}")
    ProductResponse getProductById(@PathVariable("productId") Long productId);
}
