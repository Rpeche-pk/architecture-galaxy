package com.peche.app.application.service;

import com.peche.app.application.dto.request.AddOrderItemRequest;
import com.peche.app.application.dto.request.CreateOrderRequest;
import com.peche.app.application.dto.response.OrderResponse;
import com.peche.app.application.exceptions.*;
import com.peche.app.application.mapper.OrderMapper;
import com.peche.app.application.port.in.*;
import com.peche.app.application.port.out.CustomerPort;
import com.peche.app.application.port.out.DeliveryAddressPort;
import com.peche.app.application.port.out.OrderPort;
import com.peche.app.application.port.out.ProductPort;
import com.peche.app.domain.entity.Customer;
import com.peche.app.domain.entity.DeliveryAddress;
import com.peche.app.domain.entity.Order;
import com.peche.app.domain.entity.Product;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class OrderService implements
        CreateOrderUseCase,
        ConfirmOrderUseCase,
        ChangeOrderStatusUseCase,
        GetOrderByIdUseCase,
        GetCustomerOrdersUseCase,
        GetActiveOrdersUseCase {

    private final OrderPort orderPort;
    private final CustomerPort customerPort;
    private final DeliveryAddressPort deliveryAddressPort;
    private final ProductPort productPort;
    private final OrderMapper orderMapper;

    public OrderService(OrderPort orderPort,
                       CustomerPort customerPort,
                       DeliveryAddressPort deliveryAddressPort,
                       ProductPort productPort,
                       OrderMapper orderMapper) {
        this.orderPort = orderPort;
        this.customerPort = customerPort;
        this.deliveryAddressPort = deliveryAddressPort;
        this.productPort = productPort;
        this.orderMapper = orderMapper;
    }

    @Override
    public OrderResponse execute(CreateOrderRequest request) {
        // Buscar y validar cliente
        Customer customer = customerPort.findById(request.customerId())
            .orElseThrow(() -> new CustomerNotFoundException(request.customerId()));

        // Buscar y validar dirección de entrega
        DeliveryAddress deliveryAddress = deliveryAddressPort.findById(request.deliveryAddressId())
            .orElseThrow(() -> new DeliveryAddressNotFoundException(request.deliveryAddressId()));

        // Crear la orden (el dominio valida la relación cliente-dirección)
        Order order = Order.create(customer, deliveryAddress, request.paymentMethod());

        // Agregar items a la orden
        for (AddOrderItemRequest itemRequest : request.items()) {
            Product product = productPort.findById(itemRequest.productId())
                .orElseThrow(() -> new ProductNotFoundException(itemRequest.productId()));

            // Agregar item (el dominio valida stock y disponibilidad)
            order.addItem(product, itemRequest.quantity(), itemRequest.observations());

            // Reducir stock del producto
            product.reduceStock(itemRequest.quantity());
            productPort.save(product);
        }

        // Persistir orden
        Order savedOrder = orderPort.save(order);

        // Retornar DTO de respuesta
        return orderMapper.toResponse(savedOrder);
    }

    @Override
    public OrderResponse confirmOrder(Long orderId) {
        Order order = orderPort.findById(orderId)
            .orElseThrow(() -> new OrderNotFoundException(orderId));

        try {
            order.confirm();
        } catch (IllegalStateException e) {
            throw new BusinessOperationException("No se puede confirmar la orden: " + e.getMessage(), e);
        }

        Order confirmedOrder = orderPort.save(order);
        return orderMapper.toResponse(confirmedOrder);
    }

    @Override
    public OrderResponse startPreparing(Long orderId) {
        Order order = findOrderById(orderId);

        try {
            order.startPreparing();
        } catch (IllegalStateException e) {
            throw new BusinessOperationException("No se puede iniciar preparación: " + e.getMessage(), e);
        }

        Order updatedOrder = orderPort.save(order);
        return orderMapper.toResponse(updatedOrder);
    }

    @Override
    public OrderResponse markAsReady(Long orderId) {
        Order order = findOrderById(orderId);

        try {
            order.markAsReady();
        } catch (IllegalStateException e) {
            throw new BusinessOperationException("No se puede marcar como lista: " + e.getMessage(), e);
        }

        Order updatedOrder = orderPort.save(order);
        return orderMapper.toResponse(updatedOrder);
    }

    @Override
    public OrderResponse startDelivery(Long orderId) {
        Order order = findOrderById(orderId);

        try {
            order.startDelivery();
        } catch (IllegalStateException e) {
            throw new BusinessOperationException("No se puede iniciar entrega: " + e.getMessage(), e);
        }

        Order updatedOrder = orderPort.save(order);
        return orderMapper.toResponse(updatedOrder);
    }

    @Override
    public OrderResponse markAsDelivered(Long orderId) {
        Order order = findOrderById(orderId);

        try {
            order.markAsDelivered();
        } catch (IllegalStateException e) {
            throw new BusinessOperationException("No se puede marcar como entregada: " + e.getMessage(), e);
        }

        Order updatedOrder = orderPort.save(order);
        return orderMapper.toResponse(updatedOrder);
    }

    @Override
    public OrderResponse cancel(Long orderId) {
        Order order = findOrderById(orderId);

        try {
            // Si la orden se cancela, devolver el stock
            order.getItems().forEach(item -> {
                Product product = productPort.findById(item.getProduct().getId())
                    .orElseThrow(() -> new ProductNotFoundException(item.getProduct().getId()));
                product.addStock(item.getQuantity());
                productPort.save(product);
            });

            order.cancel();
        } catch (IllegalStateException e) {
            throw new BusinessOperationException("No se puede cancelar la orden: " + e.getMessage(), e);
        }

        Order cancelledOrder = orderPort.save(order);
        return orderMapper.toResponse(cancelledOrder);
    }

    @Override
    @Transactional(readOnly = true)
    public OrderResponse getOrderById(Long orderId) {
        Order order = findOrderById(orderId);
        return orderMapper.toResponse(order);
    }

    @Override
    @Transactional(readOnly = true)
    public List<OrderResponse> getCustomerOrders(Long customerId) {
        List<Order> orders = orderPort.findByCustomerId(customerId);
        return orderMapper.toResponseList(orders);
    }

    @Override
    @Transactional(readOnly = true)
    public List<OrderResponse> getActiveOrders() {
        List<Order> orders = orderPort.findActiveOrders();
        return orderMapper.toResponseList(orders);
    }

    private Order findOrderById(Long orderId) {
        return orderPort.findById(orderId)
            .orElseThrow(() -> new OrderNotFoundException(orderId));
    }
}

