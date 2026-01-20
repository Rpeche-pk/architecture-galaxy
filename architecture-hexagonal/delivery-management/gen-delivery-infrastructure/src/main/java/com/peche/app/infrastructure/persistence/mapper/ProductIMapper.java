package com.peche.app.infrastructure.persistence.mapper;

import com.peche.app.domain.entities.Product;
import com.peche.app.infrastructure.persistence.entity.ProductEntity;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ProductIMapper {

    /**
     * Convierte de entidad JPA a entidad de dominio
     */
    @Mapping(target = "available", source = "available")
    Product toDomain(ProductEntity entity);

    /**
     * Convierte de entidad de dominio a entidad JPA
     */
    @Mapping(target = "available", source = "available")
    ProductEntity toEntity(Product domain);

    /**
     * Convierte lista de entidades JPA a lista de entidades de dominio
     */
    List<Product> toDomainList(List<ProductEntity> entities);

    /**
     * Convierte lista de entidades de dominio a lista de entidades JPA
     */
    List<ProductEntity> toEntityList(List<Product> domains);

    /**
     * Actualiza una entidad JPA existente con datos del dominio
     */
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    void updateEntityFromDomain(Product domain, @MappingTarget ProductEntity entity);
}

