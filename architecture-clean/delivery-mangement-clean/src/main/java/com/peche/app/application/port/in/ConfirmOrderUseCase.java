package com.peche.app.application.port.in;

import com.peche.app.application.dto.response.OrderResponse;

/**
 * Puerto de entrada (Use Case) para confirmar una orden
 */
public interface ConfirmOrderUseCase {

    /**
     * Confirma una orden
     *
     * @param orderId ID de la orden
     * @return orden confirmada
     * @throws com.peche.app.application.exceptions.OrderNotFoundException si la orden no existe
     * @throws com.peche.app.application.exceptions.BusinessOperationException si no se puede confirmar
     */
    OrderResponse confirmOrder(Long orderId);
}

