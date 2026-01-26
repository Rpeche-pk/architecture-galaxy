package com.peche.app.application.mapper;

import com.peche.app.application.dto.request.CreateCustomerRequest;
import com.peche.app.application.dto.request.UpdateCustomerRequest;
import com.peche.app.application.dto.response.CustomerResponse;
import com.peche.app.domain.entity.Customer;

import java.util.List;

/**
 * Mapper para Customer con métodos default (Interface Segregation Principle)
 */
public interface CustomerMapper {

    /**
     * Convierte entidad a DTO de respuesta
     */
    default CustomerResponse toResponse(Customer customer) {
        if (customer == null) {
            return null;
        }

        return new CustomerResponse(
            customer.getId(),
            customer.getName(),
            customer.getEmail(),
            customer.getPhone(),
            customer.isActive(),
            customer.getCreatedAt(),
            customer.getUpdatedAt()
        );
    }

    /**
     * Convierte lista de entidades a lista de DTOs
     */
    default List<CustomerResponse> toResponseList(List<Customer> customers) {
        if (customers == null) {
            return List.of();
        }
        return customers.stream()
            .map(this::toResponse)
            .toList();
    }

    /**
     * Convierte DTO de creación a entidad
     */
    default Customer toEntity(CreateCustomerRequest request) {
        if (request == null) {
            return null;
        }

        return Customer.create(
            request.name(),
            request.email(),
            request.phone()
        );
    }

    /**
     * Actualiza una entidad existente con los datos del DTO
     */
    default void updateEntity(Customer customer, UpdateCustomerRequest request) {
        if (customer == null || request == null) {
            return;
        }

        customer.updatePersonalInfo(request.name(), request.phone());
    }
}

