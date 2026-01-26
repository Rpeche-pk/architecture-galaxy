package com.peche.app.application.port.in;

import com.peche.app.application.dto.response.ProductResponse;

import java.util.List;

/**
 * Puerto de entrada (Use Case) para listar productos disponibles
 */
public interface GetAvailableProductsUseCase {

    /**
     * Lista todos los productos disponibles
     *
     * @return lista de productos disponibles
     */
    List<ProductResponse> execute();
}

