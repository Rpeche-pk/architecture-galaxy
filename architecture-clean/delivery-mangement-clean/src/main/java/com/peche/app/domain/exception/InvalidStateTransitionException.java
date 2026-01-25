package com.peche.app.domain.exception;

/**
 * Excepción lanzada cuando se intenta realizar una transición de estado inválida
 */
public class InvalidStateTransitionException extends BusinessRuleException {

    public InvalidStateTransitionException(String currentState, String targetState) {
        super(String.format("No se puede cambiar del estado '%s' al estado '%s'",
                currentState, targetState));
    }
}

