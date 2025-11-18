package com.lrpa.app.persistance.repository;

import com.lrpa.app.persistance.entity.CategoriaProducto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface CategoriaProductoRepository extends JpaRepository<CategoriaProducto, Long> {
    //? PROYECCIONES FUNCIONAN DEL LADO PROPIETARIO hacia AL LADO INVERSO
    @Query("SELECT c FROM CategoriaProducto c WHERE lower(c.nombre) LIKE LOWER(CONCAT('%', :nombre, '%'))")
    Optional<CategoriaProducto> findNameCategoryByName(@Param("nombre") String nombre);

}