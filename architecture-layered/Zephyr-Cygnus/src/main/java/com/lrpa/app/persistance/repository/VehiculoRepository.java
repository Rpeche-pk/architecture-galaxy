package com.lrpa.app.persistance.repository;

import com.lrpa.app.persistance.entity.Vehiculo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VehiculoRepository extends JpaRepository<Vehiculo, Long> {
}