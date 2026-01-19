package com.peche.app.infrastructure.persistence.adapter;

import com.peche.app.application.port.output.DeliveryAddressRepositoryPort;
import com.peche.app.domain.entities.DeliveryAddress;
import com.peche.app.infrastructure.persistence.entity.DeliveryAddressEntity;
import com.peche.app.infrastructure.persistence.mapper.DeliveryAddressMapper;
import com.peche.app.infrastructure.persistence.repository.DeliveryAddressJpaRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

/**
 * Adaptador de persistencia para DeliveryAddress
 * Implementa el patrón Adapter de la arquitectura hexagonal
 */
@Component
public class DeliveryAddressRepositoryAdapter implements DeliveryAddressRepositoryPort {

    private final DeliveryAddressJpaRepository jpaRepository;
    private final DeliveryAddressMapper mapper;

    public DeliveryAddressRepositoryAdapter(DeliveryAddressJpaRepository jpaRepository,
                                           DeliveryAddressMapper mapper) {
        this.jpaRepository = jpaRepository;
        this.mapper = mapper;
    }

    /**
     * Guarda o actualiza una dirección
     */
    @Override
    public DeliveryAddress save(DeliveryAddress address) {
        DeliveryAddressEntity entity = mapper.toEntity(address);
        DeliveryAddressEntity saved = jpaRepository.save(entity);
        return mapper.toDomain(saved);
    }

    /**
     * Busca una dirección por ID
     */
    @Override
    public Optional<DeliveryAddress> findById(Long id) {
        return jpaRepository.findById(id)
                .map(mapper::toDomain);
    }

    /**
     * Busca todas las direcciones
     */
    @Override
    public List<DeliveryAddress> findAll() {
        List<DeliveryAddressEntity> entities = jpaRepository.findAll();
        return mapper.toDomainList(entities);
    }

    /**
     * Busca direcciones por ciudad
     */
    @Override
    public List<DeliveryAddress> findByCity(String city) {
        List<DeliveryAddressEntity> entities = jpaRepository.findByCity(city);
        return mapper.toDomainList(entities);
    }

    /**
     * Busca direcciones por estado
     */
    @Override
    public List<DeliveryAddress> findByState(String state) {
        List<DeliveryAddressEntity> entities = jpaRepository.findByState(state);
        return mapper.toDomainList(entities);
    }

    /**
     * Busca direcciones por código postal
     */
    @Override
    public List<DeliveryAddress> findByZipCode(String zipCode) {
        List<DeliveryAddressEntity> entities = jpaRepository.findByZipCode(zipCode);
        return mapper.toDomainList(entities);
    }

    /**
     * Elimina una dirección por ID
     */
    @Override
    public void deleteById(Long id) {
        jpaRepository.deleteById(id);
    }

    /**
     * Verifica si existe una dirección con el ID especificado
     */
    @Override
    public boolean existsById(Long id) {
        return jpaRepository.existsById(id);
    }

    /**
     * Busca direcciones con coordenadas
     */
    public List<DeliveryAddress> findAddressesWithCoordinates() {
        List<DeliveryAddressEntity> entities = jpaRepository.findAddressesWithCoordinates();
        return mapper.toDomainList(entities);
    }

    /**
     * Busca direcciones por ciudad y estado
     */
    public List<DeliveryAddress> findByCityAndState(String city, String state) {
        List<DeliveryAddressEntity> entities = jpaRepository.findByCityAndState(city, state);
        return mapper.toDomainList(entities);
    }
}

