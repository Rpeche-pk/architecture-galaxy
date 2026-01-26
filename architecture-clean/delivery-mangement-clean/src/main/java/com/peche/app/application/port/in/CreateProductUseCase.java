package com.peche.app.application.port.in;

import com.peche.app.application.dto.request.CreateProductRequest;
import com.peche.app.application.dto.response.ProductResponse;

/**
 * Puerto de entrada (Use Case) para crear un producto
 */
public interface CreateProductUseCase {

    /**
     * Crea un nuevo producto
     *
     * @param request datos del producto
     * @return producto creado
     */
    ProductResponse execute(CreateProductRequest request);
}

