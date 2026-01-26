package com.peche.app.application.port.in;

import com.peche.app.application.dto.response.OrderResponse;

/**
 * Puerto de entrada (Use Case) para cambiar el estado de una orden
 */
public interface ChangeOrderStatusUseCase {

    /**
     * Inicia la preparación de una orden
     */
    OrderResponse startPreparing(Long orderId);

    /**
     * Marca una orden como lista
     */
    OrderResponse markAsReady(Long orderId);

    /**
     * Inicia la entrega de una orden
     */
    OrderResponse startDelivery(Long orderId);

    /**
     * Marca una orden como entregada
     */
    OrderResponse markAsDelivered(Long orderId);

    /**
     * Cancela una orden
     */
    OrderResponse cancel(Long orderId);
}

