package com.peche.app.application.mapper;

import com.peche.app.application.dto.request.CreateProductRequest;
import com.peche.app.application.dto.response.ProductResponse;
import com.peche.app.domain.entity.Product;
import com.peche.app.domain.valueobject.Money;

import java.util.List;

/**
 * Mapper para Product con métodos default
 */
public interface ProductMapper {

    /**
     * Convierte entidad a DTO de respuesta
     */
    default ProductResponse toResponse(Product product) {
        if (product == null) {
            return null;
        }

        return new ProductResponse(
            product.getId(),
            product.getName(),
            product.getDescription(),
            product.getPrice().getAmount(),
            product.getStock(),
            product.getCategory(),
            product.isAvailable(),
            product.getCreatedAt(),
            product.getUpdatedAt()
        );
    }

    /**
     * Convierte lista de entidades a lista de DTOs
     */
    default List<ProductResponse> toResponseList(List<Product> products) {
        if (products == null) {
            return List.of();
        }
        return products.stream()
            .map(this::toResponse)
            .toList();
    }

    /**
     * Convierte DTO de creación a entidad
     */
    default Product toEntity(CreateProductRequest request) {
        if (request == null) {
            return null;
        }

        return Product.create(
            request.name(),
            request.description(),
            Money.of(request.price()),
            request.stock(),
            request.category()
        );
    }
}

