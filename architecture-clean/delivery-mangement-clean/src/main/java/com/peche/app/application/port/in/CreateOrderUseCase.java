package com.peche.app.application.port.in;

import com.peche.app.application.dto.request.CreateOrderRequest;
import com.peche.app.application.dto.response.OrderResponse;

/**
 * Puerto de entrada (Use Case) para crear una orden
 */
public interface CreateOrderUseCase {

    /**
     * Crea una nueva orden
     *
     * @param request datos de la orden
     * @return orden creada
     * @throws com.peche.app.application.exceptions.CustomerNotFoundException si el cliente no existe
     * @throws com.peche.app.application.exceptions.DeliveryAddressNotFoundException si la dirección no existe
     * @throws com.peche.app.application.exceptions.ProductNotFoundException si algún producto no existe
     */
    OrderResponse execute(CreateOrderRequest request);
}

