package com.peche.app.infrastructure.persistence.repository;

import com.peche.app.infrastructure.persistence.entity.CustomerEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CustomerJpaRepository extends JpaRepository<CustomerEntity, Long> {

    /**
     * Busca un cliente por su email
     */
    Optional<CustomerEntity> findByEmail(String email);

    /**
     * Busca clientes por su estado activo/inactivo
     */
    List<CustomerEntity> findByActive(Boolean active);

    /**
     * Busca clientes activos por nombre (búsqueda parcial)
     */
    @Query("SELECT c FROM CustomerEntity c WHERE c.active = true AND LOWER(c.name) LIKE LOWER(CONCAT('%', :name, '%'))")
    List<CustomerEntity> findActiveCustomersByNameContaining(@Param("name") String name);

    /**
     * Verifica si existe un cliente con el email dado
     */
    boolean existsByEmail(String email);

    /**
     * Cuenta los clientes activos
     */
    long countByActive(Boolean active);
}

