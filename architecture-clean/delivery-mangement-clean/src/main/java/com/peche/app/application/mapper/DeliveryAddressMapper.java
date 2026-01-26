package com.peche.app.application.mapper;

import com.peche.app.application.dto.request.CreateDeliveryAddressRequest;
import com.peche.app.application.dto.response.DeliveryAddressResponse;
import com.peche.app.domain.entity.DeliveryAddress;

import java.util.List;

/**
 * Mapper para DeliveryAddress con métodos default
 */
public interface DeliveryAddressMapper {

    /**
     * Convierte entidad a DTO de respuesta
     */
    default DeliveryAddressResponse toResponse(DeliveryAddress address) {
        if (address == null) {
            return null;
        }

        return new DeliveryAddressResponse(
            address.getId(),
            address.getCustomerId(),
            address.getStreet(),
            address.getNumber(),
            address.getComplement(),
            address.getNeighborhood(),
            address.getCity(),
            address.getState(),
            address.getZipCode(),
            address.getReference(),
            address.getFullAddress(),
            address.isDefaultAddress(),
            address.isActive(),
            address.getCreatedAt(),
            address.getUpdatedAt()
        );
    }

    /**
     * Convierte lista de entidades a lista de DTOs
     */
    default List<DeliveryAddressResponse> toResponseList(List<DeliveryAddress> addresses) {
        if (addresses == null) {
            return List.of();
        }
        return addresses.stream()
            .map(this::toResponse)
            .toList();
    }

    /**
     * Convierte DTO de creación a entidad
     */
    default DeliveryAddress toEntity(CreateDeliveryAddressRequest request) {
        if (request == null) {
            return null;
        }

        return DeliveryAddress.create(
            request.customerId(),
            request.street(),
            request.number(),
            request.neighborhood(),
            request.city(),
            request.state(),
            request.zipCode(),
            request.complement(),
            request.reference()
        );
    }
}

