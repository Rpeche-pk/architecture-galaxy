package com.peche.app.infrastructure.web.controller;

import com.peche.app.application.port.input.CustomerUseCase;
import com.peche.app.application.port.input.DeliveryAddressUseCase;
import com.peche.app.application.port.input.OrderUseCase;
import com.peche.app.application.port.input.ProductUseCase;
import com.peche.app.domain.entities.*;
import com.peche.app.infrastructure.web.dto.ApiResponse;
import com.peche.app.infrastructure.web.dto.OrderRequest;
import com.peche.app.infrastructure.web.dto.OrderResponse;
import com.peche.app.infrastructure.web.exception.ResourceNotFoundException;
import com.peche.app.infrastructure.web.mapper.OrderMapper;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@Slf4j
@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderUseCase orderUseCase;
    private final CustomerUseCase customerUseCase;
    private final DeliveryAddressUseCase deliveryAddressUseCase;
    private final ProductUseCase productUseCase;
    private final OrderMapper orderMapper;

    public OrderController(
            OrderUseCase orderUseCase,
            CustomerUseCase customerUseCase,
            DeliveryAddressUseCase deliveryAddressUseCase,
            ProductUseCase productUseCase,
            OrderMapper orderMapper) {
        this.orderUseCase = orderUseCase;
        this.customerUseCase = customerUseCase;
        this.deliveryAddressUseCase = deliveryAddressUseCase;
        this.productUseCase = productUseCase;
        this.orderMapper = orderMapper;
    }


    @PostMapping
    public ResponseEntity<ApiResponse<OrderResponse>> createOrder(@Valid @RequestBody OrderRequest request) {
        log.info("Creando nuevo pedido para el cliente: {}", request.getCustomerId());

        Customer customer = customerUseCase.findCustomerById(request.getCustomerId())
                .orElseThrow(() -> new ResourceNotFoundException("Cliente no encontrado"));

        DeliveryAddress deliveryAddress = deliveryAddressUseCase.findAddressById(request.getDeliveryAddressId())
                .orElseThrow(() -> new ResourceNotFoundException("Dirección de entrega no encontrada"));

        // Crear orden
        Order order = new Order(null, customer, deliveryAddress);
        order.setDeliveryFee(request.getDeliveryFee());
        order.setPaymentMethod(request.getPaymentMethod());

        // Agregar items
        for (OrderRequest.OrderItemRequest itemRequest : request.getItems()) {
            Product product = productUseCase.findProductById(itemRequest.getProductId())
                    .orElseThrow(() -> new ResourceNotFoundException("Producto no encontrado: " + itemRequest.getProductId()));

            OrderItem orderItem = new OrderItem(null, product, itemRequest.getQuantity());
            order.addItem(orderItem);
        }

        // Validar y crear
        order.validate();
        Order createdOrder = orderUseCase.createOrder(order);

        log.info("Pedido creado exitosamente con ID: {}", createdOrder.getId());

        OrderResponse response = orderMapper.toResponse(createdOrder);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiResponse.success("Pedido creado exitosamente", response));
    }


    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<OrderResponse>> getOrderById(@PathVariable Long id) {
        log.info("Consultando pedido con ID: {}", id);

        Order order = orderUseCase.findOrderById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Pedido no encontrado"));

        OrderResponse response = orderMapper.toResponse(order);
        return ResponseEntity.ok(ApiResponse.success(response));
    }


    @PatchMapping("/{id}/status")
    public ResponseEntity<ApiResponse<OrderResponse>> updateOrderStatus(
            @PathVariable Long id,
            @RequestParam Order.OrderStatus status) {

        log.info("Actualizando estado del pedido {} a {}", id, status);

        Order updatedOrder = orderUseCase.updateOrderStatus(id, status);
        OrderResponse response = orderMapper.toResponse(updatedOrder);

        return ResponseEntity.ok(
                ApiResponse.success("Estado del pedido actualizado exitosamente", response));
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> cancelOrder(@PathVariable Long id) {
        log.info("Cancelando pedido con ID: {}", id);

        orderUseCase.cancelOrder(id);

        return ResponseEntity.ok(
                ApiResponse.success("Pedido cancelado exitosamente", null));
    }

    @GetMapping("/customer/{customerId}")
    public ResponseEntity<ApiResponse<List<OrderResponse>>> getOrdersByCustomer(
            @PathVariable Long customerId) {

        log.info("Consultando pedidos del cliente: {}", customerId);

        List<Order> orders = orderUseCase.getOrdersByCustomer(customerId);
        List<OrderResponse> responses = orderMapper.toResponseList(orders);

        return ResponseEntity.ok(ApiResponse.success(responses));
    }


    @GetMapping("/status/{status}")
    public ResponseEntity<ApiResponse<List<OrderResponse>>> getOrdersByStatus(
            @PathVariable Order.OrderStatus status) {

        log.info("Consultando pedidos con estado: {}", status);

        List<Order> orders = orderUseCase.getOrdersByStatus(status);
        List<OrderResponse> responses = orderMapper.toResponseList(orders);

        return ResponseEntity.ok(ApiResponse.success(responses));
    }
}
