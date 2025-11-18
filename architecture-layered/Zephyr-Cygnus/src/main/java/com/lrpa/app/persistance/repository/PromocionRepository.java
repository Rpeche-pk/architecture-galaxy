package com.lrpa.app.persistance.repository;

import com.lrpa.app.persistance.entity.Promocion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.lang.NonNull;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface PromocionRepository extends JpaRepository<Promocion, Long> {
    @Query("select p from Promocion p where :fecha between p.fechaInicio and p.fechaFin")
    @NonNull
    Optional<Promocion> test(@Param("fecha") LocalDateTime fecha);

    @Query("SELECT pro FROM Promocion pro LEFT JOIN FETCH pro.producto")
    List<Promocion> getAllPromocionByProducto();
}