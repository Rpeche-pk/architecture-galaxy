package com.peche.app.application.port.out;

import com.peche.app.domain.entity.Order;
import com.peche.app.domain.enums.OrderStatus;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

/**
 * Puerto de salida para Order
 */
public interface OrderPort {

    /**
     * Guarda o actualiza una orden
     */
    Order save(Order order);

    /**
     * Busca una orden por ID
     */
    Optional<Order> findById(Long id);

    /**
     * Lista todas las órdenes de un cliente
     */
    List<Order> findByCustomerId(Long customerId);

    /**
     * Lista órdenes por estado
     */
    List<Order> findByStatus(OrderStatus status);

    /**
     * Lista órdenes de un cliente por estado
     */
    List<Order> findByCustomerIdAndStatus(Long customerId, OrderStatus status);

    /**
     * Lista órdenes activas (no finalizadas)
     */
    List<Order> findActiveOrders();

    /**
     * Lista órdenes en un rango de fechas
     */
    List<Order> findByDateRange(LocalDateTime startDate, LocalDateTime endDate);

    /**
     * Cuenta órdenes por estado
     */
    long countByStatus(OrderStatus status);

    /**
     * Elimina una orden
     */
    void delete(Long id);
}

