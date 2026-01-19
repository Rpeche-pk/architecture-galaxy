package com.peche.app.application.port.output;

import com.peche.app.domain.entities.Product;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

/**
 * Puerto de salida para operaciones de persistencia de Product
 * Define el contrato que debe cumplir cualquier adaptador de persistencia
 */
public interface ProductRepositoryPort {

    /**
     * Guarda o actualiza un producto
     * @param product Producto a guardar
     * @return Producto guardado con el ID generado
     */
    Product save(Product product);

    /**
     * Busca un producto por su ID
     * @param id ID del producto
     * @return Optional con el producto si existe
     */
    Optional<Product> findById(Long id);

    /**
     * Busca todos los productos
     * @return Lista de todos los productos
     */
    List<Product> findAll();

    /**
     * Busca productos por categoría
     * @param category Categoría del producto
     * @return Lista de productos de la categoría
     */
    List<Product> findByCategory(String category);

    /**
     * Busca productos disponibles
     * @return Lista de productos disponibles
     */
    List<Product> findAllAvailable();

    /**
     * Busca productos con stock disponible
     * @return Lista de productos con stock > 0
     */
    List<Product> findByStockGreaterThan(Integer minStock);

    /**
     * Busca productos por rango de precio
     * @param minPrice Precio mínimo
     * @param maxPrice Precio máximo
     * @return Lista de productos en el rango
     */
    List<Product> findByPriceBetween(BigDecimal minPrice, BigDecimal maxPrice);

    /**
     * Elimina un producto por su ID
     * @param id ID del producto a eliminar
     */
    void deleteById(Long id);

    /**
     * Verifica si existe un producto con el ID especificado
     * @param id ID del producto
     * @return true si existe, false en caso contrario
     */
    boolean existsById(Long id);
}

