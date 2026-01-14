package com.marketplace.order_service.infraestructure.persinstence.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.marketplace.order_service.infraestructure.persinstence.entity.OrderEntity;

@Repository
public interface OrderRepositoryJPA extends JpaRepository<OrderEntity, Long> {
    
}
