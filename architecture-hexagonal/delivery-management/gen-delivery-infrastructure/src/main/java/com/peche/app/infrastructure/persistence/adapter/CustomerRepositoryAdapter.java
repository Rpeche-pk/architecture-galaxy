package com.peche.app.infrastructure.persistence.adapter;

import com.peche.app.application.port.output.CustomerRepositoryPort;
import com.peche.app.domain.entities.Customer;
import com.peche.app.infrastructure.persistence.entity.CustomerEntity;
import com.peche.app.infrastructure.persistence.mapper.CustomerIMapper;
import com.peche.app.infrastructure.persistence.repository.CustomerJpaRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class CustomerRepositoryAdapter implements CustomerRepositoryPort {

    private final CustomerJpaRepository jpaRepository;
    private final CustomerIMapper mapper;

    public CustomerRepositoryAdapter(
            CustomerJpaRepository jpaRepository,
            CustomerIMapper mapper) {
        this.jpaRepository = jpaRepository;
        this.mapper = mapper;
    }

    /**
     * Guarda o actualiza un cliente
     */
    public Customer save(Customer customer) {
        CustomerEntity entity = mapper.toEntity(customer);
        CustomerEntity saved = jpaRepository.save(entity);
        return mapper.toDomain(saved);
    }

    /**
     * Busca un cliente por ID
     */
    public Optional<Customer> findById(Long id) {
        return jpaRepository.findById(id)
                .map(mapper::toDomain);
    }

    /**
     * Busca un cliente por email
     */
    public Optional<Customer> findByEmail(String email) {
        return jpaRepository.findByEmail(email)
                .map(mapper::toDomain);
    }

    /**
     * Busca todos los clientes activos
     */
    public List<Customer> findActiveCustomers() {
        List<CustomerEntity> entities = jpaRepository.findByActive(true);
        return mapper.toDomainList(entities);
    }

    /**
     * Busca todos los clientes
     */
    public List<Customer> findAll() {
        List<CustomerEntity> entities = jpaRepository.findAll();
        return mapper.toDomainList(entities);
    }

    @Override
    public List<Customer> findAllActive() {
        return List.of();
    }

    /**
     * Busca clientes activos por nombre
     */
    public List<Customer> findActiveCustomersByName(String name) {
        List<CustomerEntity> entities = jpaRepository.findActiveCustomersByNameContaining(name);
        return mapper.toDomainList(entities);
    }

    /**
     * Verifica si existe un cliente con el email dado
     */
    @Override
    public boolean existsByEmail(String email) {
        return jpaRepository.existsByEmail(email);
    }

    /**
     * Elimina un cliente por ID
     */
    @Override
    public void deleteById(Long id) {
        jpaRepository.deleteById(id);
    }

    /**
     * Cuenta los clientes activos
     */
    public long countActiveCustomers() {
        return jpaRepository.countByActive(true);
    }
}

