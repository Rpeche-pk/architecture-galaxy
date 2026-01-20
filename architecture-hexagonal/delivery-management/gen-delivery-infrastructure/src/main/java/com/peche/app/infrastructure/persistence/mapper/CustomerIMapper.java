package com.peche.app.infrastructure.persistence.mapper;

import com.peche.app.domain.entities.Customer;
import com.peche.app.infrastructure.persistence.entity.CustomerEntity;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CustomerIMapper {

    /**
     * Convierte de entidad JPA a entidad de dominio
     */
    @Mapping(target = "active", source = "active")
    Customer toDomain(CustomerEntity entity);

    /**
     * Convierte de entidad de dominio a entidad JPA
     */
    @Mapping(target = "active", source = "active")
    CustomerEntity toEntity(Customer domain);

    /**
     * Convierte lista de entidades JPA a lista de entidades de dominio
     */
    List<Customer> toDomainList(List<CustomerEntity> entities);

    /**
     * Convierte lista de entidades de dominio a lista de entidades JPA
     */
    List<CustomerEntity> toEntityList(List<Customer> domains);

    /**
     * Actualiza una entidad JPA existente con datos del dominio
     */
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    void updateEntityFromDomain(Customer domain, @MappingTarget CustomerEntity entity);
}

