package com.peche.app.application.port.in;

import com.peche.app.application.dto.response.CustomerResponse;

import java.util.List;

/**
 * Puerto de entrada (Use Case) para listar todos los clientes activos
 */
public interface GetAllActiveCustomersUseCase {

    /**
     * Lista todos los clientes activos
     *
     * @return lista de clientes activos
     */
    List<CustomerResponse> execute();
}

