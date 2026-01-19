package com.peche.app.domain.entities;

import com.peche.app.domain.exceptions.InvalidOrderItemException;

import java.math.BigDecimal;
import java.util.Objects;

public class OrderItem {

    private Long id;
    private Product product;
    private Integer quantity;
    private BigDecimal unitPrice;
    private BigDecimal subtotal;
    private String observations;

    public OrderItem() {
    }

    public OrderItem(Long id, Product product, Integer quantity) {
        this.id = id;
        this.setProduct(product);
        this.setQuantity(quantity);
        this.unitPrice = product.getPrice();
        this.calculateSubtotal();
    }

    public OrderItem(Product product, Integer quantity) {
        this(null, product, quantity);
    }

    public void updateQuantity(Integer newQuantity) {
        this.setQuantity(newQuantity);
        this.calculateSubtotal();
    }

    public void addObservations(String observations) {
        this.observations = observations;
    }

    public void calculateSubtotal() {
        if (this.unitPrice != null && this.quantity != null) {
            this.subtotal = this.unitPrice.multiply(BigDecimal.valueOf(this.quantity));
        }
    }

    public boolean hasEnoughStock() {
        return product.getStock() >= quantity;
    }

    private void validateProduct(Product product) {
        if (product == null) {
            throw new InvalidOrderItemException("El producto no puede ser nulo");
        }
        if (!product.isAvailable()) {
            throw new InvalidOrderItemException("El producto no está disponible: " + product.getName());
        }
    }

    private void validateQuantity(Integer quantity) {
        if (quantity == null || quantity <= 0) {
            throw new InvalidOrderItemException("La cantidad debe ser mayor a 0");
        }
    }

    // Getters y Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        validateProduct(product);
        this.product = product;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        validateQuantity(quantity);
        this.quantity = quantity;
    }

    public BigDecimal getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(BigDecimal unitPrice) {
        this.unitPrice = unitPrice;
    }

    public BigDecimal getSubtotal() {
        return subtotal;
    }

    public void setSubtotal(BigDecimal subtotal) {
        this.subtotal = subtotal;
    }

    public String getObservations() {
        return observations;
    }

    public void setObservations(String observations) {
        this.observations = observations;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        OrderItem orderItem = (OrderItem) o;
        return Objects.equals(id, orderItem.id) && Objects.equals(product, orderItem.product);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, product);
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

