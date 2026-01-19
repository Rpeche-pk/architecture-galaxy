package com.peche.app.domain.entities;

import com.peche.app.domain.exceptions.InvalidProductException;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Objects;

public class Product {

    private Long id;
    private String name;
    private String description;
    private BigDecimal price;
    private Integer stock;
    private String category;
    private boolean available;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public Product() {
        this.available = true;
        this.stock = 0;
        this.createdAt = LocalDateTime.now();
    }

    public Product(Long id, String name, String description, BigDecimal price, Integer stock, String category) {
        this();
        this.id = id;
        this.setName(name);
        this.setDescription(description);
        this.setPrice(price);
        this.setStock(stock);
        this.setCategory(category);
    }

    public void updatePrice(BigDecimal newPrice) {
        this.setPrice(newPrice);
        this.updatedAt = LocalDateTime.now();
    }

    public void markAsAvailable() {
        this.available = true;
        this.updatedAt = LocalDateTime.now();
    }

    public void markAsUnavailable() {
        this.available = false;
        this.updatedAt = LocalDateTime.now();
    }

    /**
     * Valida todos los campos obligatorios del producto
     * @throws InvalidProductException si algún campo es inválido
     */
    public void validate() {
        validateName(this.name);
        validatePrice(this.price);
        validateStock(this.stock);
        validateCategory(this.category);
    }

    /**
     * Actualiza la información básica del producto
     */
    public void updateInfo(String name, String description, BigDecimal price, String category) {
        this.setName(name);
        this.setDescription(description);
        this.setPrice(price);
        this.setCategory(category);
        this.updatedAt = LocalDateTime.now();
    }

    /**
     * Agrega stock al producto
     * @param quantity cantidad a agregar (debe ser positiva)
     */
    public void addStock(Integer quantity) {
        if (quantity == null || quantity <= 0) {
            throw new InvalidProductException("La cantidad a agregar debe ser mayor a 0");
        }
        this.stock += quantity;
        this.updatedAt = LocalDateTime.now();
    }

    /**
     * Remueve stock del producto
     * @param quantity cantidad a remover (debe ser positiva y no exceder el stock actual)
     */
    public void removeStock(Integer quantity) {
        if (quantity == null || quantity <= 0) {
            throw new InvalidProductException("La cantidad a remover debe ser mayor a 0");
        }
        if (this.stock < quantity) {
            throw new InvalidProductException("Stock insuficiente. Disponible: " + this.stock + ", solicitado: " + quantity);
        }
        this.stock -= quantity;
        this.updatedAt = LocalDateTime.now();
    }

    private void validateName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new InvalidProductException("El nombre del producto no puede estar vacío");
        }
        if (name.length() < 3 || name.length() > 100) {
            throw new InvalidProductException("El nombre debe tener entre 3 y 100 caracteres");
        }
    }

    private void validatePrice(BigDecimal price) {
        if (price == null) {
            throw new InvalidProductException("El precio no puede ser nulo");
        }
        if (price.compareTo(BigDecimal.ZERO) <= 0) {
            throw new InvalidProductException("El precio debe ser mayor a 0");
        }
    }

    private void validateStock(Integer stock) {
        if (stock == null || stock < 0) {
            throw new InvalidProductException("El stock no puede ser negativo");
        }
    }

    private void validateCategory(String category) {
        if (category == null || category.trim().isEmpty()) {
            throw new InvalidProductException("La categoría no puede estar vacía");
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

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description != null ? description.trim() : null;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        validatePrice(price);
        this.price = price;
    }

    public Integer getStock() {
        return stock;
    }

    public void setStock(Integer stock) {
        validateStock(stock);
        this.stock = stock;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        validateCategory(category);
        this.category = category.trim();
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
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
        Product product = (Product) o;
        return Objects.equals(id, product.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "Product{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", price=" + price +
                ", stock=" + stock +
                ", category='" + category + '\'' +
                ", available=" + available +
                '}';
    }
}

