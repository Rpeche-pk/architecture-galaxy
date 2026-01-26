package com.peche.app.application.port.out;

import com.peche.app.domain.entity.Product;

import java.util.List;
import java.util.Optional;

/**
 * Puerto de salida para Product
 */
public interface ProductPort {

    /**
     * Guarda o actualiza un producto
     */
    Product save(Product product);

    /**
     * Busca un producto por ID
     */
    Optional<Product> findById(Long id);

    /**
     * Lista todos los productos disponibles
     */
    List<Product> findAllAvailable();

    /**
     * Lista productos por categoría
     */
    List<Product> findByCategory(String category);

    /**
     * Lista productos disponibles por categoría
     */
    List<Product> findAvailableByCategory(String category);

    /**
     * Busca productos por nombre (búsqueda parcial)
     */
    List<Product> findByNameContaining(String name);

    /**
     * Lista todos los productos
     */
    List<Product> findAll();

    /**
     * Verifica si existe un producto por ID
     */
    boolean existsById(Long id);

    /**
     * Elimina un producto
     */
    void delete(Long id);
}

