package com.peche.app.domain.entity;

import com.peche.app.domain.enums.OrderStatus;
import com.peche.app.domain.valueobject.Money;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;


public class Order {
    private static final Money MINIMUM_ORDER_AMOUNT = Money.of(java.math.BigDecimal.valueOf(10.00));
    private static final Money DEFAULT_DELIVERY_FEE = Money.of(java.math.BigDecimal.valueOf(5.00));
    private static final int MAX_ITEMS_PER_ORDER = 50;

    private Long id;
    private Customer customer;
    private DeliveryAddress deliveryAddress;
    private List<OrderItem> items;
    private OrderStatus status;
    private Money totalAmount;
    private Money deliveryFee;
    private String paymentMethod;
    private LocalDateTime orderDate;
    private LocalDateTime deliveryDate;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    private Order() {
        this.items = new ArrayList<>();
    }

    /**
     * Crea una nueva orden
     */
    public static Order create(Customer customer, DeliveryAddress deliveryAddress, String paymentMethod) {
        validateCustomer(customer);
        validateDeliveryAddress(deliveryAddress, customer);
        validatePaymentMethod(paymentMethod);

        Order order = new Order();
        order.customer = customer;
        order.deliveryAddress = deliveryAddress;
        order.paymentMethod = paymentMethod;
        order.status = OrderStatus.PENDING;
        order.deliveryFee = DEFAULT_DELIVERY_FEE;
        order.totalAmount = Money.zero();
        order.orderDate = LocalDateTime.now();
        order.createdAt = LocalDateTime.now();
        order.updatedAt = LocalDateTime.now();

        return order;
    }

    /**
     * Reconstruir desde persistencia
     */
    public static Order reconstruct(Long id, Customer customer, DeliveryAddress deliveryAddress,
                                   List<OrderItem> items, OrderStatus status, Money totalAmount,
                                   Money deliveryFee, String paymentMethod, LocalDateTime orderDate,
                                   LocalDateTime deliveryDate, LocalDateTime createdAt,
                                   LocalDateTime updatedAt) {
        Order order = new Order();
        order.id = id;
        order.customer = customer;
        order.deliveryAddress = deliveryAddress;
        order.items = new ArrayList<>(items);
        order.status = status;
        order.totalAmount = totalAmount;
        order.deliveryFee = deliveryFee;
        order.paymentMethod = paymentMethod;
        order.orderDate = orderDate;
        order.deliveryDate = deliveryDate;
        order.createdAt = createdAt;
        order.updatedAt = updatedAt;
        return order;
    }

    // Reglas de negocio principales

    /**
     * Agrega un item a la orden
     */
    public void addItem(Product product, Integer quantity, String observations) {
        validateOrderCanBeModified();

        if (items.size() >= MAX_ITEMS_PER_ORDER) {
            throw new IllegalStateException("Se ha alcanzado el máximo de items por orden (" + MAX_ITEMS_PER_ORDER + ")");
        }

        // Verificar si el producto ya existe en la orden
        boolean productExists = items.stream()
                .anyMatch(item -> item.getProduct().getId().equals(product.getId()));

        if (productExists) {
            throw new IllegalStateException("El producto ya existe en la orden. Use updateItemQuantity para modificarlo");
        }

        OrderItem newItem = OrderItem.create(product, quantity, observations);
        items.add(newItem);
        recalculateTotal();
        this.updatedAt = LocalDateTime.now();
    }

    /**
     * Remueve un item de la orden
     */
    public void removeItem(Long itemId) {
        validateOrderCanBeModified();

        boolean removed = items.removeIf(item -> item.getId().equals(itemId));

        if (!removed) {
            throw new IllegalArgumentException("Item no encontrado en la orden");
        }

        recalculateTotal();
        this.updatedAt = LocalDateTime.now();
    }

    /**
     * Actualiza la cantidad de un item
     */
    public void updateItemQuantity(Long itemId, Integer newQuantity) {
        validateOrderCanBeModified();

        OrderItem item = items.stream()
                .filter(i -> i.getId().equals(itemId))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Item no encontrado en la orden"));

        item.updateQuantity(newQuantity);
        recalculateTotal();
        this.updatedAt = LocalDateTime.now();
    }

    /**
     * Confirma la orden
     */
    public void confirm() {
        validateOrderCanBeConfirmed();
        changeStatus(OrderStatus.CONFIRMED);
    }

    /**
     * Marca la orden como en preparación
     */
    public void startPreparing() {
        changeStatus(OrderStatus.PREPARING);
    }

    /**
     * Marca la orden como lista
     */
    public void markAsReady() {
        changeStatus(OrderStatus.READY);
    }

    /**
     * Marca la orden como en camino
     */
    public void startDelivery() {
        changeStatus(OrderStatus.IN_DELIVERY);
    }

    /**
     * Marca la orden como entregada
     */
    public void markAsDelivered() {
        changeStatus(OrderStatus.DELIVERED);
        this.deliveryDate = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    /**
     * Cancela la orden
     */
    public void cancel() {
        if (!status.canBeCancelled()) {
            throw new IllegalStateException("La orden no puede ser cancelada en estado: " + status.getDescription());
        }
        changeStatus(OrderStatus.CANCELLED);
    }

    /**
     * Actualiza el método de pago
     */
    public void updatePaymentMethod(String newPaymentMethod) {
        validateOrderCanBeModified();
        validatePaymentMethod(newPaymentMethod);
        this.paymentMethod = newPaymentMethod;
        this.updatedAt = LocalDateTime.now();
    }

    /**
     * Actualiza la tarifa de delivery
     */
    public void updateDeliveryFee(Money newDeliveryFee) {
        if (newDeliveryFee == null) {
            throw new IllegalArgumentException("La tarifa de delivery no puede ser nula");
        }
        this.deliveryFee = newDeliveryFee;
        recalculateTotal();
        this.updatedAt = LocalDateTime.now();
    }

    /**
     * Calcula el total de items (sin delivery)
     */
    public Money calculateItemsTotal() {
        return items.stream()
                .map(OrderItem::getSubtotal)
                .reduce(Money.zero(), Money::add);
    }

    /**
     * Recalcula el total de la orden
     */
    private void recalculateTotal() {
        Money itemsTotal = calculateItemsTotal();
        this.totalAmount = itemsTotal.add(this.deliveryFee);
    }

    /**
     * Cambia el estado de la orden
     */
    private void changeStatus(OrderStatus newStatus) {
        if (!this.status.canTransitionTo(newStatus)) {
            throw new IllegalStateException("No se puede cambiar de " +
                this.status.getDescription() + " a " + newStatus.getDescription());
        }
        this.status = newStatus;
        this.updatedAt = LocalDateTime.now();
    }

    // Validaciones

    private static void validateCustomer(Customer customer) {
        if (customer == null) {
            throw new IllegalArgumentException("El cliente no puede ser nulo");
        }
        if (!customer.canPlaceOrder()) {
            throw new IllegalStateException("El cliente no está activo y no puede realizar órdenes");
        }
    }

    private static void validateDeliveryAddress(DeliveryAddress address, Customer customer) {
        if (address == null) {
            throw new IllegalArgumentException("La dirección de entrega no puede ser nula");
        }
        if (!address.canBeUsedForDelivery()) {
            throw new IllegalStateException("La dirección de entrega no está activa");
        }
        if (!address.getCustomerId().equals(customer.getId())) {
            throw new IllegalArgumentException("La dirección no pertenece al cliente");
        }
    }

    private static void validatePaymentMethod(String paymentMethod) {
        if (paymentMethod == null || paymentMethod.trim().isEmpty()) {
            throw new IllegalArgumentException("El método de pago no puede estar vacío");
        }
        // Aquí podrías validar contra métodos de pago permitidos
        List<String> allowedMethods = List.of("EFECTIVO", "TARJETA", "TRANSFERENCIA", "MERCADOPAGO");
        if (!allowedMethods.contains(paymentMethod.toUpperCase())) {
            throw new IllegalArgumentException("Método de pago no válido: " + paymentMethod);
        }
    }

    private void validateOrderCanBeModified() {
        if (this.status.isFinalState()) {
            throw new IllegalStateException("No se puede modificar una orden en estado: " + status.getDescription());
        }
        if (this.status != OrderStatus.PENDING) {
            throw new IllegalStateException("Solo se pueden modificar órdenes en estado PENDIENTE");
        }
    }

    private void validateOrderCanBeConfirmed() {
        if (items.isEmpty()) {
            throw new IllegalStateException("No se puede confirmar una orden sin items");
        }

        Money itemsTotal = calculateItemsTotal();
        if (itemsTotal.isLessThan(MINIMUM_ORDER_AMOUNT)) {
            throw new IllegalStateException("El monto mínimo de la orden es " + MINIMUM_ORDER_AMOUNT);
        }
    }

    // Getters

    public Long getId() {
        return id;
    }

    public Customer getCustomer() {
        return customer;
    }

    public DeliveryAddress getDeliveryAddress() {
        return deliveryAddress;
    }

    public List<OrderItem> getItems() {
        return Collections.unmodifiableList(items);
    }

    public OrderStatus getStatus() {
        return status;
    }

    public Money getTotalAmount() {
        return totalAmount;
    }

    public Money getDeliveryFee() {
        return deliveryFee;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public LocalDateTime getOrderDate() {
        return orderDate;
    }

    public LocalDateTime getDeliveryDate() {
        return deliveryDate;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public int getItemCount() {
        return items.size();
    }

    public boolean isPending() {
        return this.status == OrderStatus.PENDING;
    }

    public boolean isDelivered() {
        return this.status == OrderStatus.DELIVERED;
    }

    public boolean isCancelled() {
        return this.status == OrderStatus.CANCELLED;
    }

    @Override
    public String toString() {
        return "Order{" +
                "id=" + id +
                ", customer=" + customer.getName() +
                ", status=" + status.getDescription() +
                ", totalAmount=" + totalAmount +
                ", itemCount=" + items.size() +
                ", orderDate=" + orderDate +
                '}';
    }
}

