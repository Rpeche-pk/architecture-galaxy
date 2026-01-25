package com.peche.app.domain.entity;

import java.time.LocalDateTime;
import java.util.Objects;

public class DeliveryAddress {
    private Long id;
    private Long customerId;
    private String street;
    private String number;
    private String complement;
    private String neighborhood;
    private String city;
    private String state;
    private String zipCode;
    private String reference;
    private boolean defaultAddress;
    private boolean active;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    private DeliveryAddress() {
    }

    public static DeliveryAddress create(Long customerId, String street, String number,
                                        String neighborhood, String city, String state,
                                        String zipCode, String complement, String reference) {
        DeliveryAddress address = new DeliveryAddress();
        address.customerId = Objects.requireNonNull(customerId, "El ID del cliente no puede ser nulo");
        address.validateAndSetStreet(street);
        address.validateAndSetNumber(number);
        address.validateAndSetNeighborhood(neighborhood);
        address.validateAndSetCity(city);
        address.validateAndSetState(state);
        address.validateAndSetZipCode(zipCode);
        address.complement = complement;
        address.reference = reference;
        address.defaultAddress = false;
        address.active = true;
        address.createdAt = LocalDateTime.now();
        address.updatedAt = LocalDateTime.now();
        return address;
    }

    /**
     * Reconstruir desde persistencia
     */
    public static DeliveryAddress reconstruct(Long id, Long customerId, String street, String number,
                                             String complement, String neighborhood, String city,
                                             String state, String zipCode, String reference,
                                             boolean defaultAddress, boolean active,
                                             LocalDateTime createdAt, LocalDateTime updatedAt) {
        DeliveryAddress address = new DeliveryAddress();
        address.id = id;
        address.customerId = customerId;
        address.street = street;
        address.number = number;
        address.complement = complement;
        address.neighborhood = neighborhood;
        address.city = city;
        address.state = state;
        address.zipCode = zipCode;
        address.reference = reference;
        address.defaultAddress = defaultAddress;
        address.active = active;
        address.createdAt = createdAt;
        address.updatedAt = updatedAt;
        return address;
    }

    // Reglas de negocio

    public void updateAddress(String street, String number, String neighborhood,
                             String city, String state, String zipCode,
                             String complement, String reference) {
        validateAndSetStreet(street);
        validateAndSetNumber(number);
        validateAndSetNeighborhood(neighborhood);
        validateAndSetCity(city);
        validateAndSetState(state);
        validateAndSetZipCode(zipCode);
        this.complement = complement;
        this.reference = reference;
        this.updatedAt = LocalDateTime.now();
    }

    public void markAsDefault() {
        this.defaultAddress = true;
        this.updatedAt = LocalDateTime.now();
    }

    public void unmarkAsDefault() {
        this.defaultAddress = false;
        this.updatedAt = LocalDateTime.now();
    }

    public void activate() {
        if (this.active) {
            throw new IllegalStateException("La dirección ya está activa");
        }
        this.active = true;
        this.updatedAt = LocalDateTime.now();
    }

    public void deactivate() {
        if (!this.active) {
            throw new IllegalStateException("La dirección ya está inactiva");
        }
        if (this.defaultAddress) {
            throw new IllegalStateException("No se puede desactivar la dirección predeterminada");
        }
        this.active = false;
        this.updatedAt = LocalDateTime.now();
    }

    public String getFullAddress() {
        StringBuilder fullAddress = new StringBuilder();
        fullAddress.append(street).append(", ").append(number);
        if (complement != null && !complement.trim().isEmpty()) {
            fullAddress.append(" - ").append(complement);
        }
        fullAddress.append(", ").append(neighborhood);
        fullAddress.append(", ").append(city).append(" - ").append(state);
        fullAddress.append(", CEP: ").append(zipCode);
        return fullAddress.toString();
    }

    public boolean canBeUsedForDelivery() {
        return this.active;
    }

    // Validaciones

    private void validateAndSetStreet(String street) {
        if (street == null || street.trim().isEmpty()) {
            throw new IllegalArgumentException("La calle no puede estar vacía");
        }
        if (street.length() > 200) {
            throw new IllegalArgumentException("La calle no puede exceder 200 caracteres");
        }
        this.street = street.trim();
    }

    private void validateAndSetNumber(String number) {
        if (number == null || number.trim().isEmpty()) {
            throw new IllegalArgumentException("El número no puede estar vacío");
        }
        if (number.length() > 20) {
            throw new IllegalArgumentException("El número no puede exceder 20 caracteres");
        }
        this.number = number.trim();
    }

    private void validateAndSetNeighborhood(String neighborhood) {
        if (neighborhood == null || neighborhood.trim().isEmpty()) {
            throw new IllegalArgumentException("El barrio no puede estar vacío");
        }
        if (neighborhood.length() > 100) {
            throw new IllegalArgumentException("El barrio no puede exceder 100 caracteres");
        }
        this.neighborhood = neighborhood.trim();
    }

    private void validateAndSetCity(String city) {
        if (city == null || city.trim().isEmpty()) {
            throw new IllegalArgumentException("La ciudad no puede estar vacía");
        }
        if (city.length() > 100) {
            throw new IllegalArgumentException("La ciudad no puede exceder 100 caracteres");
        }
        this.city = city.trim();
    }

    private void validateAndSetState(String state) {
        if (state == null || state.trim().isEmpty()) {
            throw new IllegalArgumentException("El estado no puede estar vacío");
        }
        if (state.length() > 2) {
            throw new IllegalArgumentException("El estado debe ser una sigla de 2 caracteres");
        }
        this.state = state.trim().toUpperCase();
    }

    private void validateAndSetZipCode(String zipCode) {
        if (zipCode == null || zipCode.trim().isEmpty()) {
            throw new IllegalArgumentException("El código postal no puede estar vacío");
        }
        String cleanZipCode = zipCode.replaceAll("[^0-9]", "");
        if (cleanZipCode.length() != 8) {
            throw new IllegalArgumentException("El código postal debe tener 8 dígitos");
        }
        this.zipCode = cleanZipCode;
    }

    // Getters

    public Long getId() {
        return id;
    }

    public Long getCustomerId() {
        return customerId;
    }

    public String getStreet() {
        return street;
    }

    public String getNumber() {
        return number;
    }

    public String getComplement() {
        return complement;
    }

    public String getNeighborhood() {
        return neighborhood;
    }

    public String getCity() {
        return city;
    }

    public String getState() {
        return state;
    }

    public String getZipCode() {
        return zipCode;
    }

    public String getReference() {
        return reference;
    }

    public boolean isDefaultAddress() {
        return defaultAddress;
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
        return "DeliveryAddress{" +
                "id=" + id +
                ", fullAddress='" + getFullAddress() + '\'' +
                ", defaultAddress=" + defaultAddress +
                ", active=" + active +
                '}';
    }
}

