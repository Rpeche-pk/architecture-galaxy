package com.peche.app.infrastructure.persistence.repository;

import com.peche.app.infrastructure.persistence.entity.OrderItemEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderItemJpaRepository extends JpaRepository<OrderItemEntity, Long> {

    /**
     * Cuenta items por orden
     */
    @Query("SELECT COUNT(oi) FROM OrderItemEntity oi WHERE oi.order.id = :orderId")
    long countByOrderId(@Param("orderId") Long orderId);

    /**
     * Busca los productos más vendidos
     */
    @Query("SELECT oi.product.id, SUM(oi.quantity) as total FROM OrderItemEntity oi " +
           "GROUP BY oi.product.id ORDER BY total DESC")
    List<Object[]> findMostSoldProducts();
}

