package com.peche.app.domain.exception;

/**
 * Excepción lanzada cuando una entidad no es encontrada
 */
public class EntityNotFoundException extends DomainException {

    public EntityNotFoundException(String entityName, Long id) {
        super(String.format("%s con ID %d no fue encontrado", entityName, id));
    }

    public EntityNotFoundException(String message) {
        super(message);
    }
}

