package com.peche.app.application.service;

import com.peche.app.application.port.input.OrderUseCase;
import com.peche.app.application.port.output.OrderRepositoryPort;
import com.peche.app.domain.entities.Order;
import com.peche.app.domain.exceptions.InvalidOrderException;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public class OrderService implements OrderUseCase {

    private final OrderRepositoryPort orderRepository;

    public OrderService(OrderRepositoryPort orderRepository) {
        this.orderRepository = orderRepository;
    }

    @Override
    public Order createOrder(Order order) {
        // Validar el pedido
        order.validate();

        // Calcular el total
        order.calculateTotal();

        // Guardar el pedido
        return orderRepository.save(order);
    }

    @Override
    public Order updateOrder(Long id, Order order) {
        // Verificar que el pedido existe
        Order existingOrder = orderRepository.findById(id)
                .orElseThrow(() -> new InvalidOrderException("Pedido no encontrado con ID: " + id));

        // Actualizar campos permitidos
        existingOrder.updateDetails(order.getCustomer(), order.getDeliveryAddress(),
                order.getItems(), order.getDeliveryFee(), order.getPaymentMethod());

        // Recalcular total
        existingOrder.calculateTotal();

        // Validar y guardar
        existingOrder.validate();
        return orderRepository.save(existingOrder);
    }

    @Override
    public Optional<Order> findOrderById(Long id) {
        return orderRepository.findById(id);
    }

    @Override
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    @Override
    public List<Order> getOrdersByCustomer(Long customerId) {
        return orderRepository.findByCustomerId(customerId);
    }

    @Override
    public List<Order> getOrdersByStatus(Order.OrderStatus status) {
        return orderRepository.findByStatus(status);
    }

    @Override
    public List<Order> getOrdersByDateRange(LocalDateTime startDate, LocalDateTime endDate) {
        return orderRepository.findByDateRange(startDate, endDate);
    }

    @Override
    public Order updateOrderStatus(Long id, Order.OrderStatus status) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new InvalidOrderException("Pedido no encontrado con ID: " + id));

        switch (status) {
            case CONFIRMED:
                order.confirm();
                break;
            case IN_PREPARATION:
                order.startPreparation();
                break;
            case IN_DELIVERY:
                order.startDelivery();
                break;
            case DELIVERED:
                order.deliver();
                break;
            case CANCELLED:
                order.cancel();
                break;
            default:
                throw new InvalidOrderException("Estado no válido: " + status);
        }

        return orderRepository.save(order);
    }

    @Override
    public void cancelOrder(Long id) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new InvalidOrderException("Pedido no encontrado con ID: " + id));

        order.cancel();
        orderRepository.save(order);
    }

    @Override
    public void deleteOrder(Long id) {
        if (orderRepository.findById(id).isEmpty()) {
            throw new InvalidOrderException("Pedido no encontrado con ID: " + id);
        }
        orderRepository.deleteById(id);
    }

    @Override
    public Order calculateOrderTotal(Order order) {
        order.calculateTotal();
        return order;
    }
}

