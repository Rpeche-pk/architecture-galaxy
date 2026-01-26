package com.peche.app.application.port.in;

import java.math.BigDecimal;

/**
 * Puerto de entrada (Use Case) para actualizar precio de un producto
 */
public interface UpdateProductPriceUseCase {

    /**
     * Actualiza el precio de un producto
     *
     * @param productId ID del producto
     * @param newPrice nuevo precio
     * @throws com.peche.app.application.exceptions.ProductNotFoundException si el producto no existe
     */
    void execute(Long productId, BigDecimal newPrice);
}

