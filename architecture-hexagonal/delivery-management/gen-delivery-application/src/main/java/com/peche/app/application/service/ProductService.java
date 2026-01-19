package com.peche.app.application.service;

import com.peche.app.application.port.input.ProductUseCase;
import com.peche.app.application.port.output.ProductRepositoryPort;
import com.peche.app.domain.entities.Product;
import com.peche.app.domain.exceptions.InvalidProductException;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

/**
 * Servicio de aplicación para la gestión de productos
 * Implementa los casos de uso definidos en ProductUseCase
 * Sin anotaciones - configuración manual con @Bean
 */
public class ProductService implements ProductUseCase {

    private final ProductRepositoryPort productRepository;

    public ProductService(ProductRepositoryPort productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    public Product createProduct(Product product) {
        // Validar el producto
        product.validate();

        // Guardar el producto
        return productRepository.save(product);
    }

    @Override
    public Product updateProduct(Long id, Product product) {
        // Verificar que el producto existe
        Product existingProduct = productRepository.findById(id)
                .orElseThrow(() -> new InvalidProductException("Producto no encontrado con ID: " + id));

        // Actualizar campos
        existingProduct.updateInfo(product.getName(), product.getDescription(),
                product.getPrice(), product.getCategory());

        // Validar y guardar
        existingProduct.validate();
        return productRepository.save(existingProduct);
    }

    @Override
    public Optional<Product> findProductById(Long id) {
        return productRepository.findById(id);
    }

    @Override
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    @Override
    public List<Product> getProductsByCategory(String category) {
        return productRepository.findByCategory(category);
    }

    @Override
    public List<Product> getAvailableProducts() {
        return productRepository.findAllAvailable();
    }

    @Override
    public List<Product> getProductsByStock(Integer minStock) {
        return productRepository.findByStockGreaterThan(minStock);
    }

    @Override
    public List<Product> getProductsByPriceRange(BigDecimal minPrice, BigDecimal maxPrice) {
        return productRepository.findByPriceBetween(minPrice, maxPrice);
    }

    @Override
    public Product updateStock(Long id, Integer quantity) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new InvalidProductException("Producto no encontrado con ID: " + id));

        // Actualizar stock (positivo para agregar, negativo para restar)
        if (quantity > 0) {
            product.addStock(quantity);
        } else if (quantity < 0) {
            product.removeStock(Math.abs(quantity));
        }

        return productRepository.save(product);
    }

    @Override
    public Product updatePrice(Long id, BigDecimal newPrice) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new InvalidProductException("Producto no encontrado con ID: " + id));

        product.updatePrice(newPrice);
        product.validate();

        return productRepository.save(product);
    }

    @Override
    public void markAsAvailable(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new InvalidProductException("Producto no encontrado con ID: " + id));

        product.markAsAvailable();
        productRepository.save(product);
    }

    @Override
    public void markAsUnavailable(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new InvalidProductException("Producto no encontrado con ID: " + id));

        product.markAsUnavailable();
        productRepository.save(product);
    }

    @Override
    public void deleteProduct(Long id) {
        if (!productRepository.existsById(id)) {
            throw new InvalidProductException("Producto no encontrado con ID: " + id);
        }
        productRepository.deleteById(id);
    }
}

