package com.peche.app.application.port.in;

import com.peche.app.application.dto.response.OrderResponse;

import java.util.List;

/**
 * Puerto de entrada (Use Case) para obtener órdenes de un cliente
 */
public interface GetCustomerOrdersUseCase {

    /**
     * Obtiene todas las órdenes de un cliente
     *
     * @param customerId ID del cliente
     * @return lista de órdenes del cliente
     */
    List<OrderResponse> getCustomerOrders(Long customerId);
}

