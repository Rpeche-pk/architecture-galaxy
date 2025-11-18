package com.lrpa.app.persistance.enums;

public enum EstadoPedido {

    NEW,  //Nuevo;
    PENDING, //Pendiente
    CONFIRMED,// Confirmado
    PROCESSING,// En proceso *
    COOKING, //Cocinando
    OUT_FOR_DELIVERY,// En camino de entrega  *
    DELIVERED, // Entregado  *
    PAYED, //PAGADO *
    DONE,// HECHO
    REJECTED, // Rechazado  *
    RETURNED; //Devuelto

    private static final EstadoPedido[] statuses = values();
    public EstadoPedido next() {
        return statuses[(this.ordinal() + 1) % statuses.length];
    }
}
