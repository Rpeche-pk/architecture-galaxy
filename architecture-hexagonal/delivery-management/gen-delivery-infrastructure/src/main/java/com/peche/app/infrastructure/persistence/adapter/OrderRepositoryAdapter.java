package com.peche.app.infrastructure.persistence.adapter;

import com.peche.app.application.port.output.OrderRepositoryPort;
import com.peche.app.domain.entities.Order;
import com.peche.app.infrastructure.persistence.entity.OrderEntity;
import com.peche.app.infrastructure.persistence.mapper.OrderIMapper;
import com.peche.app.infrastructure.persistence.repository.OrderJpaRepository;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;


@Component
public class OrderRepositoryAdapter implements OrderRepositoryPort {

    private final OrderJpaRepository jpaRepository;
    private final OrderIMapper mapper;

    public OrderRepositoryAdapter(
            OrderJpaRepository jpaRepository,
            OrderIMapper mapper) {
        this.jpaRepository = jpaRepository;
        this.mapper = mapper;
    }

    /**
     * Guarda o actualiza una orden
     */
    @Override
    public Order save(Order order) {
        OrderEntity entity = mapper.toEntity(order);
        OrderEntity saved = jpaRepository.save(entity);
        return mapper.toDomain(saved);
    }

    /**
     * Busca una orden por ID
     */
    @Override
    public Optional<Order> findById(Long id) {
        return jpaRepository.findById(id)
                .map(mapper::toDomain);
    }

    /**
     * Busca todas las órdenes
     */
    @Override
    public List<Order> findAll() {
        List<OrderEntity> entities = jpaRepository.findAll();
        return mapper.toDomainList(entities);
    }

    /**
     * Busca órdenes por cliente
     */
    @Override
    public List<Order> findByCustomerId(Long customerId) {
        List<OrderEntity> entities = jpaRepository.findByCustomerId(customerId);
        return mapper.toDomainList(entities);
    }

    /**
     * Busca órdenes por estado
     */
    @Override
    public List<Order> findByStatus(Order.OrderStatus status) {
        OrderEntity.OrderStatus entityStatus = OrderEntity.OrderStatus.valueOf(status.name());
        List<OrderEntity> entities = jpaRepository.findByStatus(entityStatus);
        return mapper.toDomainList(entities);
    }

    /**
     * Busca órdenes en un rango de fechas
     */
    @Override
    public List<Order> findByDateRange(LocalDateTime startDate, LocalDateTime endDate) {
        List<OrderEntity> entities = jpaRepository.findByOrderDateBetween(startDate, endDate);
        return mapper.toDomainList(entities);
    }

    /**
     * Elimina una orden por ID
     */
    @Override
    public void deleteById(Long id) {
        jpaRepository.deleteById(id);
    }

    /**
     * Cuenta las órdenes de un cliente
     */
    @Override
    public long countByCustomerId(Long customerId) {
        return jpaRepository.countByCustomerId(customerId);
    }
}

