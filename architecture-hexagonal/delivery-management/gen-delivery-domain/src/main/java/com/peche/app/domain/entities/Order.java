package com.peche.app.domain.entities;

import com.peche.app.domain.exceptions.InvalidOrderException;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class Order {

    private Long id;
    private Customer customer;
    private DeliveryAddress deliveryAddress;
    private List<OrderItem> items;
    private OrderStatus status;
    private BigDecimal totalAmount;
    private BigDecimal deliveryFee;
    private String paymentMethod;
    private LocalDateTime orderDate;
    private LocalDateTime deliveryDate;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public Order() {
        this.items = new ArrayList<>();
        this.status = OrderStatus.PENDING;
        this.totalAmount = BigDecimal.ZERO;
        this.deliveryFee = BigDecimal.ZERO;
        this.orderDate = LocalDateTime.now();
        this.createdAt = LocalDateTime.now();
    }

    public Order(Long id, Customer customer, DeliveryAddress deliveryAddress) {
        this();
        this.id = id;
        this.setCustomer(customer);
        this.setDeliveryAddress(deliveryAddress);
    }

    public void addItem(OrderItem item) {
        if (item == null) {
            throw new InvalidOrderException("El item no puede ser nulo");
        }
        if (!item.hasEnoughStock()) {
            throw new InvalidOrderException("Stock insuficiente para el producto: " + item.getProduct().getName());
        }
        this.items.add(item);
        this.calculateTotalAmount();
        this.updatedAt = LocalDateTime.now();
    }

    public void calculateTotalAmount() {
        this.totalAmount = this.items.stream()
                .map(OrderItem::getSubtotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add)
                .add(this.deliveryFee);
    }

    /**
     * Alias para calculateTotalAmount - usado en servicios
     */
    public void calculateTotal() {
        this.calculateTotalAmount();
    }

    /**
     * Valida toda la orden antes de ser persistida
     * @throws InvalidOrderException si alguna validación falla
     */
    public void validate() {
        if (this.customer == null) {
            throw new InvalidOrderException("El cliente no puede ser nulo");
        }
        if (this.deliveryAddress == null) {
            throw new InvalidOrderException("La dirección de entrega no puede ser nula");
        }
        if (this.items == null || this.items.isEmpty()) {
            throw new InvalidOrderException("La orden debe tener al menos un item");
        }
        // Validar que los items sean válidos
        for (OrderItem item : this.items) {
            if (item.getProduct() == null) {
                throw new InvalidOrderException("Todos los items deben tener un producto válido");
            }
            if (item.getQuantity() == null || item.getQuantity() <= 0) {
                throw new InvalidOrderException("La cantidad debe ser mayor a cero");
            }
        }
    }

    /**
     * Actualiza los detalles de la orden
     * Solo se puede actualizar si está en estado PENDING
     */
    public void updateDetails(Customer customer, DeliveryAddress deliveryAddress,
                              List<OrderItem> items, BigDecimal deliveryFee, String paymentMethod) {
        if (this.status != OrderStatus.PENDING) {
            throw new InvalidOrderException("Solo se pueden actualizar órdenes en estado PENDING");
        }

        this.setCustomer(customer);
        this.setDeliveryAddress(deliveryAddress);

        if (items != null) {
            this.items.clear();
            this.items.addAll(items);
        }

        if (deliveryFee != null) {
            this.deliveryFee = deliveryFee;
        }

        if (paymentMethod != null) {
            this.paymentMethod = paymentMethod;
        }

        this.calculateTotalAmount();
        this.updatedAt = LocalDateTime.now();
    }

    public void confirm() {
        validateOrderForConfirmation();
        this.status = OrderStatus.CONFIRMED;
        this.updatedAt = LocalDateTime.now();
    }

    public void startPreparation() {
        if (this.status != OrderStatus.CONFIRMED) {
            throw new InvalidOrderException("Solo se pueden preparar órdenes confirmadas");
        }
        this.status = OrderStatus.IN_PREPARATION;
        this.updatedAt = LocalDateTime.now();
    }

    public void startDelivery() {
        if (this.status != OrderStatus.IN_PREPARATION && this.status != OrderStatus.CONFIRMED) {
            throw new InvalidOrderException("Solo se pueden enviar órdenes confirmadas o en preparación");
        }
        this.status = OrderStatus.IN_DELIVERY;
        this.updatedAt = LocalDateTime.now();
    }

    public void deliver() {
        if (this.status != OrderStatus.IN_DELIVERY) {
            throw new InvalidOrderException("Solo se pueden entregar órdenes en delivery");
        }
        this.status = OrderStatus.DELIVERED;
        this.deliveryDate = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    public void cancel() {
        if (this.status == OrderStatus.DELIVERED) {
            throw new InvalidOrderException("No se puede cancelar una orden ya entregada");
        }
        this.status = OrderStatus.CANCELLED;
        this.updatedAt = LocalDateTime.now();
    }

    public boolean isEmpty() {
        return this.items.isEmpty();
    }

    private void validateOrderForConfirmation() {
        if (this.customer == null) {
            throw new InvalidOrderException("El cliente no puede ser nulo");
        }
        if (this.deliveryAddress == null) {
            throw new InvalidOrderException("La dirección de entrega no puede ser nula");
        }
        if (this.items.isEmpty()) {
            throw new InvalidOrderException("La orden debe tener al menos un item");
        }
        if (this.paymentMethod == null || this.paymentMethod.trim().isEmpty()) {
            throw new InvalidOrderException("Debe especificar un método de pago");
        }
    }

    private void validateCustomer(Customer customer) {
        if (customer == null) {
            throw new InvalidOrderException("El cliente no puede ser nulo");
        }
        if (!customer.isActive()) {
            throw new InvalidOrderException("El cliente no está activo");
        }
    }

    private void validateDeliveryAddress(DeliveryAddress deliveryAddress) {
        if (deliveryAddress == null) {
            throw new InvalidOrderException("La dirección de entrega no puede ser nula");
        }
    }

    // Getters y Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        validateCustomer(customer);
        this.customer = customer;
    }

    public DeliveryAddress getDeliveryAddress() {
        return deliveryAddress;
    }

    public void setDeliveryAddress(DeliveryAddress deliveryAddress) {
        validateDeliveryAddress(deliveryAddress);
        this.deliveryAddress = deliveryAddress;
    }

    public List<OrderItem> getItems() {
        return Collections.unmodifiableList(items);
    }

    public void setItems(List<OrderItem> items) {
        this.items = items != null ? items : new ArrayList<>();
    }

    public OrderStatus getStatus() {
        return status;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(BigDecimal totalAmount) {
        this.totalAmount = totalAmount;
    }

    public BigDecimal getDeliveryFee() {
        return deliveryFee;
    }

    public void setDeliveryFee(BigDecimal deliveryFee) {
        this.deliveryFee = deliveryFee != null ? deliveryFee : BigDecimal.ZERO;
        this.calculateTotalAmount();
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public LocalDateTime getOrderDate() {
        return orderDate;
    }

    public void setOrderDate(LocalDateTime orderDate) {
        this.orderDate = orderDate;
    }

    public LocalDateTime getDeliveryDate() {
        return deliveryDate;
    }

    public void setDeliveryDate(LocalDateTime deliveryDate) {
        this.deliveryDate = deliveryDate;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Order order = (Order) o;
        return Objects.equals(id, order.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "Order{" +
                "id=" + id +
                ", customer=" + customer.getName() +
                ", status=" + status +
                ", totalAmount=" + totalAmount +
                ", orderDate=" + orderDate +
                ", items=" + items.size() +
                '}';
    }

    public enum OrderStatus {
        PENDING("Pendiente"),
        CONFIRMED("Confirmado"),
        IN_PREPARATION("En Preparación"),
        IN_DELIVERY("En camino"),
        DELIVERED("Entregado"),
        CANCELLED("Cancelado");

        private final String description;

        OrderStatus(String description) {
            this.description = description;
        }

        public String getDescription() {
            return description;
        }
    }
}

