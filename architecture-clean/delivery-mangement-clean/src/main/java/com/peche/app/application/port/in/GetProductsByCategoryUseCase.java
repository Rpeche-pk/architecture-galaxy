package com.peche.app.application.port.in;

import com.peche.app.application.dto.response.ProductResponse;

import java.util.List;

/**
 * Puerto de entrada (Use Case) para obtener productos por categoría
 */
public interface GetProductsByCategoryUseCase {

    /**
     * Obtiene productos disponibles por categoría
     *
     * @param category categoría del producto
     * @return lista de productos de la categoría
     */
    List<ProductResponse> execute(String category);
}

