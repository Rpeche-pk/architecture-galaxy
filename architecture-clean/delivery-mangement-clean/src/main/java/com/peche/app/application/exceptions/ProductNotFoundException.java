package com.peche.app.application.exceptions;

/**
 * Excepción lanzada cuando un producto no es encontrado
 */
public class ProductNotFoundException extends ApplicationException {

    public ProductNotFoundException(Long id) {
        super(String.format("Producto con ID %d no fue encontrado", id));
    }
}

