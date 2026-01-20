package com.peche.app.infrastructure.persistence.mapper;

import com.peche.app.domain.entities.Order;
import com.peche.app.infrastructure.persistence.entity.OrderEntity;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring", uses = {CustomerIMapper.class, DeliveryAddressMapper.class, OrderItemMapper.class})
public interface OrderIMapper {

    /**
     * Convierte de entidad JPA a entidad de dominio
     */
    @Mapping(target = "customer", source = "customer")
    @Mapping(target = "deliveryAddress", source = "deliveryAddress")
    @Mapping(target = "items", source = "items")
    @Mapping(target = "status", expression = "java(mapStatus(entity.getStatus()))")
    Order toDomain(OrderEntity entity);

    /**
     * Convierte de entidad de dominio a entidad JPA
     */
    @Mapping(target = "customer", source = "customer")
    @Mapping(target = "deliveryAddress", source = "deliveryAddress")
    @Mapping(target = "items", source = "items")
    @Mapping(target = "status", expression = "java(mapStatusToEntity(domain.getStatus()))")
    OrderEntity toEntity(Order domain);

    /**
     * Convierte lista de entidades JPA a lista de entidades de dominio
     */
    List<Order> toDomainList(List<OrderEntity> entities);

    /**
     * Convierte lista de entidades de dominio a lista de entidades JPA
     */
    List<OrderEntity> toEntityList(List<Order> domains);

    /**
     * Actualiza una entidad JPA existente con datos del dominio
     */
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "items", ignore = true) // Los items se manejan por separado
    void updateEntityFromDomain(Order domain, @MappingTarget OrderEntity entity);

    /**
     * Mapea el status de la entidad JPA al dominio
     */
    default Order.OrderStatus mapStatus(OrderEntity.OrderStatus entityStatus) {
        if (entityStatus == null) {
            return null;
        }
        return Order.OrderStatus.valueOf(entityStatus.name());
    }

    /**
     * Mapea el status del dominio a la entidad JPA
     */
    default OrderEntity.OrderStatus mapStatusToEntity(Order.OrderStatus domainStatus) {
        if (domainStatus == null) {
            return null;
        }
        return OrderEntity.OrderStatus.valueOf(domainStatus.name());
    }
}

