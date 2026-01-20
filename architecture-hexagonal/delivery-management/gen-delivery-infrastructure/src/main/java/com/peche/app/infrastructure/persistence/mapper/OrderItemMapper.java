package com.peche.app.infrastructure.persistence.mapper;

import com.peche.app.domain.entities.OrderItem;
import com.peche.app.infrastructure.persistence.entity.OrderItemEntity;
import org.mapstruct.*;
import org.springframework.beans.factory.annotation.Qualifier;

import java.util.List;

@Mapper(componentModel = "spring", uses = {ProductIMapper.class})
@Qualifier("orderItemPersistenceMapper")
public interface OrderItemMapper {

    /**
     * Convierte de entidad JPA a entidad de dominio
     */
    @Mapping(target = "product", source = "product")
    OrderItem toDomain(OrderItemEntity entity);

    /**
     * Convierte de entidad de dominio a entidad JPA
     */
    @Mapping(target = "order", ignore = true) // Se establece manualmente en el servicio
    @Mapping(target = "product", source = "product")
    OrderItemEntity toEntity(OrderItem domain);

    /**
     * Convierte lista de entidades JPA a lista de entidades de dominio
     */
    List<OrderItem> toDomainList(List<OrderItemEntity> entities);

    /**
     * Convierte lista de entidades de dominio a lista de entidades JPA
     */
    List<OrderItemEntity> toEntityList(List<OrderItem> domains);
}

