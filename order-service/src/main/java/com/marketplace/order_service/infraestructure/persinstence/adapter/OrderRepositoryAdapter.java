package com.marketplace.order_service.infraestructure.persinstence.adapter;

import java.util.Optional;

import org.springframework.stereotype.Component;

import com.marketplace.order_service.domain.model.Order;
import com.marketplace.order_service.domain.ports.out.OrderRepository;
import com.marketplace.order_service.infraestructure.persinstence.entity.OrderEntity;
import com.marketplace.order_service.infraestructure.persinstence.mapper.OrderMapper;
import com.marketplace.order_service.infraestructure.persinstence.repository.OrderRepositoryJPA;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class OrderRepositoryAdapter implements OrderRepository {

    private final OrderRepositoryJPA orderRepositoryJPA;
    private final OrderMapper orderMapper;

    @Override
    public Order save(Order order) { 
        OrderEntity orderEntity = orderMapper.toEntity(order);
        return this.orderMapper.toDomain(this.orderRepositoryJPA.save(orderEntity));
    }

    @Override
    public Optional<Order> findById(Long id) {
        Optional<OrderEntity> orderEntity = this.orderRepositoryJPA.findById(id);
        return orderEntity.map(this.orderMapper::toDomain);
    }
    
}
