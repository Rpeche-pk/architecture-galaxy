package com.peche.app.infrastructure.persistence.adapter;

import com.peche.app.application.port.input.OrderUseCase;
import com.peche.app.domain.entities.Order;
import com.peche.app.infrastructure.persistence.entity.OrderEntity;
import com.peche.app.infrastructure.persistence.mapper.OrderMapper;
import com.peche.app.infrastructure.persistence.repository.OrderJpaRepository;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

/**
 * Adaptador de persistencia para Order
 * Implementa el patrón Adapter de la arquitectura hexagonal
 */
@Component
public class OrderRepositoryAdapter implements OrderUseCase {

    private final OrderJpaRepository jpaRepository;
    private final OrderMapper mapper;

    public OrderRepositoryAdapter(OrderJpaRepository jpaRepository, OrderMapper mapper) {
        this.jpaRepository = jpaRepository;
        this.mapper = mapper;
    }

    /**
     * Guarda o actualiza una orden
     */
    @Override
    public Order createOrder(Order order) {
        OrderEntity entity = mapper.toEntity(order);
        OrderEntity saved = jpaRepository.save(entity);
        return mapper.toDomain(saved);
    }

    /**
     * Busca una orden por ID
     */
    @Override
    public Optional<Order> findOrderById(Long id) {
        return jpaRepository.findById(id)
                .map(mapper::toDomain);
    }

    /**
     * Busca todas las órdenes
     */
    @Override
    public List<Order> getAllOrders() {
        List<OrderEntity> entities = jpaRepository.findAll();
        return mapper.toDomainList(entities);
    }

    /**
     * Busca órdenes por cliente
     */
    @Override
    public List<Order> getOrdersByCustomer(Long customerId) {
        List<OrderEntity> entities = jpaRepository.findByCustomerId(customerId);
        return mapper.toDomainList(entities);
    }

    /**
     * Busca órdenes por estado
     */
    @Override
    public List<Order> getOrdersByStatus(Order.OrderStatus status) {
        OrderEntity.OrderStatus entityStatus = OrderEntity.OrderStatus.valueOf(status.name());
        List<OrderEntity> entities = jpaRepository.findByStatus(entityStatus);
        return mapper.toDomainList(entities);
    }

    /**
     * Busca órdenes en un rango de fechas
     */
    @Override
    public List<Order> getOrdersByDateRange(LocalDateTime startDate, LocalDateTime endDate) {
        List<OrderEntity> entities = jpaRepository.findByOrderDateBetween(startDate, endDate);
        return mapper.toDomainList(entities);
    }

    @Override
    public Order updateOrder(Long id, Order order) {
        return null;
    }

    @Override
    public Order updateOrderStatus(Long id, Order.OrderStatus status) {
        return null;
    }

    @Override
    public void cancelOrder(Long id) {

    }

    @Override
    public void deleteOrder(Long id) {

    }

    @Override
    public Order calculateOrderTotal(Order order) {
        return null;
    }
}

