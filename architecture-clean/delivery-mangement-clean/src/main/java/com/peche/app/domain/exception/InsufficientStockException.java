package com.peche.app.domain.exception;

/**
 * Excepción lanzada cuando hay stock insuficiente
 */
public class InsufficientStockException extends BusinessRuleException {

    public InsufficientStockException(String productName, int requested, int available) {
        super(String.format("Stock insuficiente para el producto '%s'. Solicitado: %d, Disponible: %d",
                productName, requested, available));
    }
}

