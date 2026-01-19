package com.peche.app.application.port.input;

import com.peche.app.domain.entities.Product;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

/**
 * Puerto de entrada para casos de uso relacionados con Product
 * Define las operaciones que puede realizar el sistema sobre productos
 */
public interface ProductUseCase {

    /**
     * Crea un nuevo producto
     * @param product Producto a crear
     * @return Producto creado con ID generado
     */
    Product createProduct(Product product);

    /**
     * Actualiza un producto existente
     * @param id ID del producto a actualizar
     * @param product Datos actualizados del producto
     * @return Producto actualizado
     */
    Product updateProduct(Long id, Product product);

    /**
     * Busca un producto por su ID
     * @param id ID del producto
     * @return Optional con el producto si existe
     */
    Optional<Product> findProductById(Long id);

    /**
     * Obtiene todos los productos
     * @return Lista de todos los productos
     */
    List<Product> getAllProducts();

    /**
     * Obtiene productos por categoría
     * @param category Categoría del producto
     * @return Lista de productos de la categoría
     */
    List<Product> getProductsByCategory(String category);

    /**
     * Obtiene productos disponibles
     * @return Lista de productos disponibles
     */
    List<Product> getAvailableProducts();

    /**
     * Obtiene productos con stock disponible
     * @param minStock Stock mínimo
     * @return Lista de productos con stock mayor al mínimo
     */
    List<Product> getProductsByStock(Integer minStock);

    /**
     * Obtiene productos por rango de precio
     * @param minPrice Precio mínimo
     * @param maxPrice Precio máximo
     * @return Lista de productos en el rango
     */
    List<Product> getProductsByPriceRange(BigDecimal minPrice, BigDecimal maxPrice);

    /**
     * Actualiza el stock de un producto
     * @param id ID del producto
     * @param quantity Cantidad a agregar (positiva) o restar (negativa)
     * @return Producto con stock actualizado
     */
    Product updateStock(Long id, Integer quantity);

    /**
     * Actualiza el precio de un producto
     * @param id ID del producto
     * @param newPrice Nuevo precio
     * @return Producto con precio actualizado
     */
    Product updatePrice(Long id, BigDecimal newPrice);

    /**
     * Marca un producto como disponible
     * @param id ID del producto
     */
    void markAsAvailable(Long id);

    /**
     * Marca un producto como no disponible
     * @param id ID del producto
     */
    void markAsUnavailable(Long id);

    /**
     * Elimina un producto
     * @param id ID del producto a eliminar
     */
    void deleteProduct(Long id);
}

