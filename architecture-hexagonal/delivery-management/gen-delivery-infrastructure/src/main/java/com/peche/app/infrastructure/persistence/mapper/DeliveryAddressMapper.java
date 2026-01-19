package com.peche.app.infrastructure.persistence.mapper;

import com.peche.app.domain.entities.DeliveryAddress;
import com.peche.app.infrastructure.persistence.entity.DeliveryAddressEntity;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring")
public interface DeliveryAddressMapper {

    /**
     * Convierte de entidad JPA a entidad de dominio
     */
    DeliveryAddress toDomain(DeliveryAddressEntity entity);

    /**
     * Convierte de entidad de dominio a entidad JPA
     */
    DeliveryAddressEntity toEntity(DeliveryAddress domain);

    /**
     * Convierte lista de entidades JPA a lista de entidades de dominio
     */
    List<DeliveryAddress> toDomainList(List<DeliveryAddressEntity> entities);

    /**
     * Convierte lista de entidades de dominio a lista de entidades JPA
     */
    List<DeliveryAddressEntity> toEntityList(List<DeliveryAddress> domains);

    /**
     * Actualiza una entidad JPA existente con datos del dominio
     */
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    void updateEntityFromDomain(DeliveryAddress domain, @MappingTarget DeliveryAddressEntity entity);
}

