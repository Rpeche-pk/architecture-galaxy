package com.peche.app.application.port.input;

import com.peche.app.domain.entities.Order;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

/**
 * Puerto de entrada para casos de uso relacionados con Order
 * Define las operaciones que puede realizar el sistema sobre pedidos
 */
public interface OrderUseCase {

    /**
     * Crea un nuevo pedido
     * @param order Pedido a crear
     * @return Pedido creado con ID generado
     */
    Order createOrder(Order order);

    /**
     * Actualiza un pedido existente
     * @param id ID del pedido a actualizar
     * @param order Datos actualizados del pedido
     * @return Pedido actualizado
     */
    Order updateOrder(Long id, Order order);

    /**
     * Busca un pedido por su ID
     * @param id ID del pedido
     * @return Optional con el pedido si existe
     */
    Optional<Order> findOrderById(Long id);

    /**
     * Obtiene todos los pedidos
     * @return Lista de todos los pedidos
     */
    List<Order> getAllOrders();

    /**
     * Obtiene pedidos por cliente
     * @param customerId ID del cliente
     * @return Lista de pedidos del cliente
     */
    List<Order> getOrdersByCustomer(Long customerId);

    /**
     * Obtiene pedidos por estado
     * @param status Estado del pedido
     * @return Lista de pedidos con el estado
     */
    List<Order> getOrdersByStatus(Order.OrderStatus status);

    /**
     * Obtiene pedidos en un rango de fechas
     * @param startDate Fecha inicial
     * @param endDate Fecha final
     * @return Lista de pedidos en el rango
     */
    List<Order> getOrdersByDateRange(LocalDateTime startDate, LocalDateTime endDate);

    /**
     * Actualiza el estado de un pedido
     * @param id ID del pedido
     * @param status Nuevo estado
     * @return Pedido actualizado
     */
    Order updateOrderStatus(Long id, Order.OrderStatus status);

    /**
     * Cancela un pedido
     * @param id ID del pedido a cancelar
     */
    void cancelOrder(Long id);

    /**
     * Elimina un pedido
     * @param id ID del pedido a eliminar
     */
    void deleteOrder(Long id);

    /**
     * Calcula el total de un pedido
     * @param order Pedido
     * @return Total calculado
     */
    Order calculateOrderTotal(Order order);
}

