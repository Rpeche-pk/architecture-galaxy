package com.peche.app.domain.entity;

import com.peche.app.domain.valueobject.Email;
import com.peche.app.domain.valueobject.Phone;

import java.time.LocalDateTime;
import java.util.Objects;

public class Customer {
    private Long id;
    private String name;
    private Email email;
    private Phone phone;
    private boolean active;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    private Customer() {
    }

    public static Customer create(String name, String email, String phone) {
        Customer customer = new Customer();
        customer.validateAndSetName(name);
        customer.email = Email.of(email);
        customer.phone = Phone.of(phone);
        customer.active = true;
        customer.createdAt = LocalDateTime.now();
        customer.updatedAt = LocalDateTime.now();
        return customer;
    }

    /**
     * Constructor para reconstruir desde persistencia
     */
    public static Customer reconstruct(Long id, String name, String email, String phone,
                                      boolean active, LocalDateTime createdAt, LocalDateTime updatedAt) {
        Customer customer = new Customer();
        customer.id = id;
        customer.name = name;
        customer.email = Email.of(email);
        customer.phone = Phone.of(phone);
        customer.active = active;
        customer.createdAt = createdAt;
        customer.updatedAt = updatedAt;
        return customer;
    }

    // Reglas de negocio

    public void updatePersonalInfo(String name, String phone) {
        validateAndSetName(name);
        this.phone = Phone.of(phone);
        this.updatedAt = LocalDateTime.now();
    }

    public void updateEmail(String newEmail) {
        Email email = Email.of(newEmail);
        if (this.email.equals(email)) {
            throw new IllegalArgumentException("El nuevo email es igual al actual");
        }
        this.email = email;
        this.updatedAt = LocalDateTime.now();
    }

    public void activate() {
        if (this.active) {
            throw new IllegalStateException("El cliente ya está activo");
        }
        this.active = true;
        this.updatedAt = LocalDateTime.now();
    }

    public void deactivate() {
        if (!this.active) {
            throw new IllegalStateException("El cliente ya está inactivo");
        }
        this.active = false;
        this.updatedAt = LocalDateTime.now();
    }

    public boolean canPlaceOrder() {
        return this.active;
    }

    private void validateAndSetName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío");
        }
        if (name.length() < 2) {
            throw new IllegalArgumentException("El nombre debe tener al menos 2 caracteres");
        }
        if (name.length() > 100) {
            throw new IllegalArgumentException("El nombre no puede exceder 100 caracteres");
        }
        this.name = name.trim();
    }

    // Getters

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email.getValue();
    }

    public String getPhone() {
        return phone.getValue();
    }

    public boolean isActive() {
        return active;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    @Override
    public String toString() {
        return "Customer{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", email=" + email +
                ", active=" + active +
                '}';
    }
}

