package com.peche.app.domain.enums;

public enum OrderStatus {
    PENDING("Pendiente"),
    CONFIRMED("Confirmada"),
    PREPARING("En Preparación"),
    READY("Lista"),
    IN_DELIVERY("En Camino"),
    DELIVERED("Entregada"),
    CANCELLED("Cancelada");

    private final String description;

    OrderStatus(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }

    public boolean canTransitionTo(OrderStatus newStatus) {
        return switch (this) {
            case PENDING -> newStatus == CONFIRMED || newStatus == CANCELLED;
            case CONFIRMED -> newStatus == PREPARING || newStatus == CANCELLED;
            case PREPARING -> newStatus == READY || newStatus == CANCELLED;
            case READY -> newStatus == IN_DELIVERY || newStatus == CANCELLED;
            case IN_DELIVERY -> newStatus == DELIVERED || newStatus == CANCELLED;
            case DELIVERED, CANCELLED -> false;
        };
    }

    public boolean isFinalState() {
        return this == DELIVERED || this == CANCELLED;
    }

    public boolean canBeCancelled() {
        return this == PENDING || this == CONFIRMED || this == PREPARING || this == READY;
    }
}

