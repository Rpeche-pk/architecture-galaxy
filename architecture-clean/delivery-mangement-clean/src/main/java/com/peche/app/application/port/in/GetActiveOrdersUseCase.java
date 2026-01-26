package com.peche.app.application.port.in;

import com.peche.app.application.dto.response.OrderResponse;

import java.util.List;

/**
 * Puerto de entrada (Use Case) para obtener órdenes activas
 */
public interface GetActiveOrdersUseCase {

    /**
     * Obtiene todas las órdenes activas (no finalizadas)
     *
     * @return lista de órdenes activas
     */
    List<OrderResponse> getActiveOrders();
}

