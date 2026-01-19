package com.peche.app.domain.entities;

import com.peche.app.domain.exceptions.InvalidCustomerException;

import java.time.LocalDateTime;
import java.util.Objects;
import java.util.regex.Pattern;

public class Customer {

    private static final Pattern EMAIL_PATTERN = Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");
    private static final Pattern PHONE_PATTERN = Pattern.compile("^\\+?[0-9]{9,15}$");

    private Long id;
    private String name;
    private String email;
    private String phone;
    private boolean active;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public Customer() {
        this.active = true;
        this.createdAt = LocalDateTime.now();
    }

    public Customer(Long id, String name, String email, String phone) {
        this();
        this.id = id;
        this.setName(name);
        this.setEmail(email);
        this.setPhone(phone);
    }

    public void activate() {
        this.active = true;
        this.updatedAt = LocalDateTime.now();
    }

    public void deactivate() {
        this.active = false;
        this.updatedAt = LocalDateTime.now();
    }

    public void updateContactInfo(String email, String phone) {
        this.setEmail(email);
        this.setPhone(phone);
        this.updatedAt = LocalDateTime.now();
    }

    public void updatePersonalInfo(String name, String email, String phone) {
        this.setName(name);
        this.setEmail(email);
        this.setPhone(phone);
        this.updatedAt = LocalDateTime.now();
    }

    /**
     * Valida todos los campos del cliente
     * @throws InvalidCustomerException si alguna validación falla
     */
    public void validate() {
        validateName(this.name);
        validateEmail(this.email);
        validatePhone(this.phone);
    }

    private void validateName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new InvalidCustomerException("El nombre del cliente no puede estar vacío");
        }
        if (name.length() < 3 || name.length() > 100) {
            throw new InvalidCustomerException("El nombre debe tener entre 3 y 100 caracteres");
        }
    }

    private void validateEmail(String email) {
        if (email == null || email.trim().isEmpty()) {
            throw new InvalidCustomerException("El email no puede estar vacío");
        }
        if (!EMAIL_PATTERN.matcher(email).matches()) {
            throw new InvalidCustomerException("El formato del email es inválido");
        }
    }

    private void validatePhone(String phone) {
        if (phone == null || phone.trim().isEmpty()) {
            throw new InvalidCustomerException("El teléfono no puede estar vacío");
        }
        if (!PHONE_PATTERN.matcher(phone).matches()) {
            throw new InvalidCustomerException("El formato del teléfono es inválido");
        }
    }

    // Getters y Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        validateName(name);
        this.name = name.trim();
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        validateEmail(email);
        this.email = email.trim().toLowerCase();
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        validatePhone(phone);
        this.phone = phone.trim();
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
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
        Customer customer = (Customer) o;
        return Objects.equals(id, customer.id) && Objects.equals(email, customer.email);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, email);
    }

    @Override
    public String toString() {
        return "Customer{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", phone='" + phone + '\'' +
                ", active=" + active +
                ", createdAt=" + createdAt +
                '}';
    }
}

