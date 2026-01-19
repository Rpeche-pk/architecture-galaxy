package com.peche.app.infrastructure.persistence.repository;

import com.peche.app.infrastructure.persistence.entity.ProductEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface ProductJpaRepository extends JpaRepository<ProductEntity, Long> {

    /**
     * Busca productos disponibles
     */
    List<ProductEntity> findByAvailable(Boolean available);

    /**
     * Busca productos por categoría
     */
    List<ProductEntity> findByCategory(String category);

    /**
     * Busca productos con stock bajo (menos de un umbral)
     */
    @Query("SELECT p FROM ProductEntity p WHERE p.stock < :threshold AND p.available = true")
    List<ProductEntity> findProductsWithLowStock(@Param("threshold") Integer threshold);

    /**
     * Busca productos por rango de precio
     */
    List<ProductEntity> findByPriceBetween(BigDecimal minPrice, BigDecimal maxPrice);
}

