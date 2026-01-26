package com.peche.app.application.port.in;

/**
 * Puerto de entrada (Use Case) para agregar stock a un producto
 */
public interface AddProductStockUseCase {

    /**
     * Agrega stock a un producto
     *
     * @param productId ID del producto
     * @param quantity cantidad a agregar
     * @throws com.peche.app.application.exceptions.ProductNotFoundException si el producto no existe
     */
    void execute(Long productId, Integer quantity);
}

