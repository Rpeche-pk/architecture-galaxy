package com.peche.app.domain.entity;

import com.peche.app.domain.valueobject.Money;

import java.time.LocalDateTime;
import java.util.Objects;

public class Product {
    private Long id;
    private String name;
    private String description;
    private Money price;
    private Integer stock;
    private String category;
    private boolean available;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    private Product() {
    }

    /**
     * Crea un nuevo producto
     */
    public static Product create(String name, String description, Money price,
                                 Integer stock, String category) {
        Product product = new Product();
        product.validateAndSetName(name);
        product.validateAndSetDescription(description);
        product.price = Objects.requireNonNull(price, "El precio no puede ser nulo");
        product.validateAndSetStock(stock);
        product.validateAndSetCategory(category);
        product.available = true;
        product.createdAt = LocalDateTime.now();
        product.updatedAt = LocalDateTime.now();
        return product;
    }

    /**
     * Reconstruir desde persistencia
     */
    public static Product reconstruct(Long id, String name, String description, Money price,
                                     Integer stock, String category, boolean available,
                                     LocalDateTime createdAt, LocalDateTime updatedAt) {
        Product product = new Product();
        product.id = id;
        product.name = name;
        product.description = description;
        product.price = price;
        product.stock = stock;
        product.category = category;
        product.available = available;
        product.createdAt = createdAt;
        product.updatedAt = updatedAt;
        return product;
    }

    // Reglas de negocio

    public void updateInfo(String name, String description, String category) {
        validateAndSetName(name);
        validateAndSetDescription(description);
        validateAndSetCategory(category);
        this.updatedAt = LocalDateTime.now();
    }

    public void updatePrice(Money newPrice) {
        if (newPrice == null) {
            throw new IllegalArgumentException("El precio no puede ser nulo");
        }
        if (newPrice.isZero()) {
            throw new IllegalArgumentException("El precio debe ser mayor a cero");
        }
        this.price = newPrice;
        this.updatedAt = LocalDateTime.now();
    }

    public void addStock(int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("La cantidad a agregar debe ser positiva");
        }
        this.stock += quantity;

        // Si se agrega stock y estaba no disponible, lo hacemos disponible
        if (!this.available && this.stock > 0) {
            this.available = true;
        }

        this.updatedAt = LocalDateTime.now();
    }

    public void reduceStock(int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("La cantidad a reducir debe ser positiva");
        }
        if (this.stock < quantity) {
            throw new IllegalStateException("Stock insuficiente. Disponible: " + this.stock + ", Solicitado: " + quantity);
        }
        this.stock -= quantity;

        // Si el stock llega a cero, marcarlo como no disponible
        if (this.stock == 0) {
            this.available = false;
        }

        this.updatedAt = LocalDateTime.now();
    }

    public void markAsAvailable() {
        if (this.stock == 0) {
            throw new IllegalStateException("No se puede marcar como disponible un producto sin stock");
        }
        if (this.available) {
            throw new IllegalStateException("El producto ya está disponible");
        }
        this.available = true;
        this.updatedAt = LocalDateTime.now();
    }

    public void markAsUnavailable() {
        if (!this.available) {
            throw new IllegalStateException("El producto ya está no disponible");
        }
        this.available = false;
        this.updatedAt = LocalDateTime.now();
    }

    public boolean canBeOrdered(int quantity) {
        return this.available && this.stock >= quantity;
    }

    public Money calculateSubtotal(int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser mayor a cero");
        }
        return this.price.multiply(quantity);
    }

    // Validaciones

    private void validateAndSetName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío");
        }
        if (name.length() < 3) {
            throw new IllegalArgumentException("El nombre debe tener al menos 3 caracteres");
        }
        if (name.length() > 100) {
            throw new IllegalArgumentException("El nombre no puede exceder 100 caracteres");
        }
        this.name = name.trim();
    }

    private void validateAndSetDescription(String description) {
        if (description != null && description.length() > 500) {
            throw new IllegalArgumentException("La descripción no puede exceder 500 caracteres");
        }
        this.description = description != null ? description.trim() : null;
    }

    private void validateAndSetStock(Integer stock) {
        if (stock == null || stock < 0) {
            throw new IllegalArgumentException("El stock no puede ser negativo");
        }
        this.stock = stock;
    }

    private void validateAndSetCategory(String category) {
        if (category == null || category.trim().isEmpty()) {
            throw new IllegalArgumentException("La categoría no puede estar vacía");
        }
        if (category.length() > 50) {
            throw new IllegalArgumentException("La categoría no puede exceder 50 caracteres");
        }
        this.category = category.trim();
    }

    // Getters

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public Money getPrice() {
        return price;
    }

    public Integer getStock() {
        return stock;
    }

    public String getCategory() {
        return category;
    }

    public boolean isAvailable() {
        return available;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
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

