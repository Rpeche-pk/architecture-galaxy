package com.peche.app.domain.entity;

import com.peche.app.domain.valueobject.Money;

import java.util.Objects;

public class OrderItem {
    private Long id;
    private Product product;
    private Integer quantity;
    private Money unitPrice;
    private Money subtotal;
    private String observations;

    private OrderItem() {
    }

    /**
     * Crea un nuevo item de orden
     */
    public static OrderItem create(Product product, Integer quantity, String observations) {
        validateProduct(product);
        validateQuantity(quantity);

        // Verificar disponibilidad del producto
        if (!product.canBeOrdered(quantity)) {
            throw new IllegalStateException("El producto '" + product.getName() +
                "' no está disponible o no hay suficiente stock. Stock disponible: " + product.getStock());
        }

        OrderItem item = new OrderItem();
        item.product = product;
        item.quantity = quantity;
        item.unitPrice = product.getPrice();
        item.subtotal = product.getPrice().multiply(quantity);
        item.observations = observations;

        return item;
    }

    /**
     * Reconstruir desde persistencia
     */
    public static OrderItem reconstruct(Long id, Product product, Integer quantity,
                                       Money unitPrice, Money subtotal, String observations) {
        OrderItem item = new OrderItem();
        item.id = id;
        item.product = product;
        item.quantity = quantity;
        item.unitPrice = unitPrice;
        item.subtotal = subtotal;
        item.observations = observations;
        return item;
    }

    // Reglas de negocio

    public void updateQuantity(Integer newQuantity) {
        validateQuantity(newQuantity);

        // Verificar stock disponible si se aumenta la cantidad
        if (newQuantity > this.quantity) {
            int additionalQuantity = newQuantity - this.quantity;
            if (!product.canBeOrdered(additionalQuantity)) {
                throw new IllegalStateException("Stock insuficiente para aumentar la cantidad");
            }
        }

        this.quantity = newQuantity;
        this.subtotal = this.unitPrice.multiply(newQuantity);
    }

    public void updateObservations(String observations) {
        if (observations != null && observations.length() > 500) {
            throw new IllegalArgumentException("Las observaciones no pueden exceder 500 caracteres");
        }
        this.observations = observations;
    }

    public Money calculateSubtotal() {
        return this.unitPrice.multiply(this.quantity);
    }

    private static void validateProduct(Product product) {
        if (product == null) {
            throw new IllegalArgumentException("El producto no puede ser nulo");
        }
        if (!product.isAvailable()) {
            throw new IllegalStateException("El producto '" + product.getName() + "' no está disponible");
        }
    }

    private static void validateQuantity(Integer quantity) {
        if (quantity == null || quantity <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser mayor a cero");
        }
        if (quantity > 100) {
            throw new IllegalArgumentException("La cantidad máxima por item es 100");
        }
    }

    // Getters

    public Long getId() {
        return id;
    }

    public Product getProduct() {
        return product;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public Money getUnitPrice() {
        return unitPrice;
    }

    public Money getSubtotal() {
        return subtotal;
    }

    public String getObservations() {
        return observations;
    }

    @Override
    public String toString() {
        return "OrderItem{" +
                "id=" + id +
                ", product=" + product.getName() +
                ", quantity=" + quantity +
                ", unitPrice=" + unitPrice +
                ", subtotal=" + subtotal +
                '}';
    }
}

