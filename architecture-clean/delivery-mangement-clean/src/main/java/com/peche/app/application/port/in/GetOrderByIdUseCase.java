package com.peche.app.application.port.in;

import com.peche.app.application.dto.response.OrderResponse;

/**
 * Puerto de entrada (Use Case) para obtener una orden por ID
 */
public interface GetOrderByIdUseCase {

    /**
     * Obtiene una orden por su ID
     *
     * @param orderId ID de la orden
     * @return orden encontrada
     * @throws com.peche.app.application.exceptions.OrderNotFoundException si la orden no existe
     */
    OrderResponse getOrderById(Long orderId);
}

