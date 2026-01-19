package com.peche.app.infrastructure.persistence.repository;

import com.peche.app.infrastructure.persistence.entity.DeliveryAddressEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DeliveryAddressJpaRepository extends JpaRepository<DeliveryAddressEntity, Long> {

    /**
     * Busca direcciones por ciudad
     */
    List<DeliveryAddressEntity> findByCity(String city);

    /**
     * Busca direcciones por estado
     */
    List<DeliveryAddressEntity> findByState(String state);

    /**
     * Busca direcciones por código postal
     */
    List<DeliveryAddressEntity> findByZipCode(String zipCode);

    /**
     * Busca direcciones que tengan coordenadas geográficas
     */
    @Query("SELECT d FROM DeliveryAddressEntity d WHERE d.latitude IS NOT NULL AND d.longitude IS NOT NULL")
    List<DeliveryAddressEntity> findAddressesWithCoordinates();

    /**
     * Busca direcciones por ciudad y estado
     */
    List<DeliveryAddressEntity> findByCityAndState(String city, String state);
}

