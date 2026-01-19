package com.peche.app.infrastructure.persistence.adapter;

import com.peche.app.application.port.output.ProductRepositoryPort;
import com.peche.app.domain.entities.Product;
import com.peche.app.infrastructure.persistence.entity.ProductEntity;
import com.peche.app.infrastructure.persistence.mapper.ProductMapper;
import com.peche.app.infrastructure.persistence.repository.ProductJpaRepository;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

/**
 * Adaptador de persistencia para Product
 * Implementa el patrón Adapter de la arquitectura hexagonal
 */
@Component
public class ProductRepositoryAdapter implements ProductRepositoryPort {

    private final ProductJpaRepository jpaRepository;
    private final ProductMapper mapper;

    public ProductRepositoryAdapter(ProductJpaRepository jpaRepository, ProductMapper mapper) {
        this.jpaRepository = jpaRepository;
        this.mapper = mapper;
    }

    /**
     * Guarda o actualiza un producto
     */
    @Override
    public Product save(Product product) {
        ProductEntity entity = mapper.toEntity(product);
        ProductEntity saved = jpaRepository.save(entity);
        return mapper.toDomain(saved);
    }

    /**
     * Busca un producto por ID
     */
    @Override
    public Optional<Product> findById(Long id) {
        return jpaRepository.findById(id)
                .map(mapper::toDomain);
    }

    /**
     * Busca todos los productos
     */
    @Override
    public List<Product> findAll() {
        List<ProductEntity> entities = jpaRepository.findAll();
        return mapper.toDomainList(entities);
    }

    /**
     * Busca productos por categoría
     */
    @Override
    public List<Product> findByCategory(String category) {
        List<ProductEntity> entities = jpaRepository.findByCategory(category);
        return mapper.toDomainList(entities);
    }

    /**
     * Busca productos disponibles
     */
    @Override
    public List<Product> findAllAvailable() {
        List<ProductEntity> entities = jpaRepository.findByAvailable(true);
        return mapper.toDomainList(entities);
    }

    /**
     * Busca productos con stock mayor a un valor
     */
    @Override
    public List<Product> findByStockGreaterThan(Integer minStock) {
        List<ProductEntity> entities = jpaRepository.findProductsWithLowStock(minStock);
        return mapper.toDomainList(entities);
    }

    /**
     * Busca productos por rango de precio
     */
    @Override
    public List<Product> findByPriceBetween(BigDecimal minPrice, BigDecimal maxPrice) {
        List<ProductEntity> entities = jpaRepository.findByPriceBetween(minPrice, maxPrice);
        return mapper.toDomainList(entities);
    }

    /**
     * Elimina un producto por ID
     */
    @Override
    public void deleteById(Long id) {
        jpaRepository.deleteById(id);
    }

    /**
     * Verifica si existe un producto con el ID especificado
     */
    @Override
    public boolean existsById(Long id) {
        return jpaRepository.existsById(id);
    }

}

