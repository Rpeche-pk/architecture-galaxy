package com.peche.app.application.port.output;

import com.peche.app.domain.entities.Order;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

/**
 * Puerto de salida para operaciones de persistencia de Order
 * Define el contrato que debe cumplir cualquier adaptador de persistencia
 */
public interface OrderRepositoryPort {

    /**
     * Guarda o actualiza un pedido
     * @param order Pedido a guardar
     * @return Pedido guardado con el ID generado
     */
    Order save(Order order);

    /**
     * Busca un pedido por su ID
     * @param id ID del pedido
     * @return Optional con el pedido si existe
     */
    Optional<Order> findById(Long id);

    /**
     * Busca todos los pedidos
     * @return Lista de todos los pedidos
     */
    List<Order> findAll();

    /**
     * Busca pedidos por ID de cliente
     * @param customerId ID del cliente
     * @return Lista de pedidos del cliente
     */
    List<Order> findByCustomerId(Long customerId);

    /**
     * Busca pedidos por estado
     * @param status Estado del pedido
     * @return Lista de pedidos con el estado especificado
     */
    List<Order> findByStatus(Order.OrderStatus status);

    /**
     * Busca pedidos en un rango de fechas
     * @param startDate Fecha inicial
     * @param endDate Fecha final
     * @return Lista de pedidos en el rango
     */
    List<Order> findByDateRange(LocalDateTime startDate, LocalDateTime endDate);

    /**
     * Elimina un pedido por su ID
     * @param id ID del pedido a eliminar
     */
    void deleteById(Long id);

    /**
     * Cuenta el total de pedidos de un cliente
     * @param customerId ID del cliente
     * @return Número de pedidos
     */
    long countByCustomerId(Long customerId);
}

