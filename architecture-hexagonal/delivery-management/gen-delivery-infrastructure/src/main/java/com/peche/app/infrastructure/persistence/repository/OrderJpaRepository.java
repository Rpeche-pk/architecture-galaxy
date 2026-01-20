package com.peche.app.infrastructure.persistence.repository;

import com.peche.app.infrastructure.persistence.entity.OrderEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface OrderJpaRepository extends JpaRepository<OrderEntity, Long> {

    /**
     * Busca órdenes por cliente
     */
    @Query("SELECT o FROM OrderEntity o WHERE o.customer.id = :customerId ORDER BY o.orderDate DESC")
    List<OrderEntity> findByCustomerId(@Param("customerId") Long customerId);

    /**
     * Busca órdenes por estado
     */
    List<OrderEntity> findByStatus(OrderEntity.OrderStatus status);

    /**
     * Busca órdenes en un rango de fechas
     */
    @Query("SELECT o FROM OrderEntity o WHERE o.orderDate BETWEEN :startDate AND :endDate ORDER BY o.orderDate DESC")
    List<OrderEntity> findByOrderDateBetween(@Param("startDate") LocalDateTime startDate, @Param("endDate") LocalDateTime endDate);

    /**
     * Cuenta las órdenes de un cliente
     */
    long countByCustomerId(Long customerId);
}

