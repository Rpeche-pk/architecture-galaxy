package com.peche.app.domain.entities;

import com.peche.app.domain.exceptions.InvalidDeliveryAddressException;

import java.time.LocalDateTime;
import java.util.Objects;

public class DeliveryAddress {

    private Long id;
    private String street;
    private String number;
    private String city;
    private String state;
    private String zipCode;
    private String reference;
    private Double latitude;
    private Double longitude;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public DeliveryAddress() {
        this.createdAt = LocalDateTime.now();
    }

    public DeliveryAddress(Long id, String street, String number, String city, String state, String zipCode) {
        this();
        this.id = id;
        this.setStreet(street);
        this.setNumber(number);
        this.setCity(city);
        this.setState(state);
        this.setZipCode(zipCode);
    }

    /**
     * Valida todos los campos obligatorios de la dirección
     * @throws InvalidDeliveryAddressException si algún campo es inválido
     */
    public void validate() {
        validateStreet(this.street);
        validateNumber(this.number);
        validateCity(this.city);
        validateState(this.state);
        validateZipCode(this.zipCode);
        validateLatitude(this.latitude);
        validateLongitude(this.longitude);
    }

    /**
     * Actualiza todos los campos de la dirección
     */
    public void updateAddress(String street, String number, String city, String state, String zipCode, String reference) {
        this.setStreet(street);
        this.setNumber(number);
        this.setCity(city);
        this.setState(state);
        this.setZipCode(zipCode);
        this.setReference(reference);
        this.updatedAt = LocalDateTime.now();
    }

    /**
     * Actualiza las coordenadas geográficas de la dirección
     */
    public void updateCoordinates(Double latitude, Double longitude) {
        this.setLatitude(latitude);
        this.setLongitude(longitude);
        this.updatedAt = LocalDateTime.now();
    }

    private void validateStreet(String street) {
        if (street == null || street.trim().isEmpty()) {
            throw new InvalidDeliveryAddressException("La calle no puede estar vacía");
        }
        if (street.length() < 3 || street.length() > 200) {
            throw new InvalidDeliveryAddressException("La calle debe tener entre 3 y 200 caracteres");
        }
    }

    private void validateNumber(String number) {
        if (number == null || number.trim().isEmpty()) {
            throw new InvalidDeliveryAddressException("El número no puede estar vacío");
        }
    }

    private void validateCity(String city) {
        if (city == null || city.trim().isEmpty()) {
            throw new InvalidDeliveryAddressException("La ciudad no puede estar vacía");
        }
    }

    private void validateState(String state) {
        if (state == null || state.trim().isEmpty()) {
            throw new InvalidDeliveryAddressException("El estado/provincia no puede estar vacío");
        }
    }

    private void validateZipCode(String zipCode) {
        if (zipCode == null || zipCode.trim().isEmpty()) {
            throw new InvalidDeliveryAddressException("El código postal no puede estar vacío");
        }
    }

    private void validateLatitude(Double latitude) {
        if (latitude != null && (latitude < -90 || latitude > 90)) {
            throw new InvalidDeliveryAddressException("La latitud debe estar entre -90 y 90");
        }
    }

    private void validateLongitude(Double longitude) {
        if (longitude != null && (longitude < -180 || longitude > 180)) {
            throw new InvalidDeliveryAddressException("La longitud debe estar entre -180 y 180");
        }
    }

    // Getters y Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getStreet() {
        return street;
    }

    public void setStreet(String street) {
        validateStreet(street);
        this.street = street.trim();
    }

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        validateNumber(number);
        this.number = number.trim();
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        validateCity(city);
        this.city = city.trim();
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        validateState(state);
        this.state = state.trim();
    }

    public String getZipCode() {
        return zipCode;
    }

    public void setZipCode(String zipCode) {
        validateZipCode(zipCode);
        this.zipCode = zipCode.trim();
    }

    public String getReference() {
        return reference;
    }

    public void setReference(String reference) {
        this.reference = reference;
    }

    public Double getLatitude() {
        return latitude;
    }

    public void setLatitude(Double latitude) {
        validateLatitude(latitude);
        this.latitude = latitude;
    }

    public Double getLongitude() {
        return longitude;
    }

    public void setLongitude(Double longitude) {
        validateLongitude(longitude);
        this.longitude = longitude;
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
        DeliveryAddress that = (DeliveryAddress) o;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "DeliveryAddress{" +
                "id=" + id +
                ", street='" + street + '\'' +
                ", number='" + number + '\'' +
                ", city='" + city + '\'' +
                ", state='" + state + '\'' +
                ", zipCode='" + zipCode + '\'' +
                '}';
    }
}

