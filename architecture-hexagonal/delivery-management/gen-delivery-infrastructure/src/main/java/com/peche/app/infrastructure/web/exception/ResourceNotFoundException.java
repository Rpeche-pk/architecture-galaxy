package com.peche.app.infrastructure.web.exception;

/**
 * Excepción lanzada cuando un recurso solicitado no se encuentra
 * Esta es una excepción de la capa de infraestructura/web
 */
public class ResourceNotFoundException extends RuntimeException {

    public ResourceNotFoundException(String message) {
        super(message);
    }

    public ResourceNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }

    public ResourceNotFoundException(String resourceName, String fieldName, Object fieldValue) {
        super(String.format("%s no encontrado con %s: '%s'", resourceName, fieldName, fieldValue));
    }
}

