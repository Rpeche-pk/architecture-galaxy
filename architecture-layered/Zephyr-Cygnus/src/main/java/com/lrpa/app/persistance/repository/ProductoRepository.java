package com.lrpa.app.persistance.repository;

import com.lrpa.app.controller.dto.requestdto.PageableDto;
import com.lrpa.app.persistance.entity.CategoriaProducto;
import com.lrpa.app.persistance.entity.Image;
import com.lrpa.app.persistance.entity.Producto;
import com.lrpa.app.persistance.enums.EstadoProducto;
import jakarta.validation.constraints.NotNull;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Meta;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ProductoRepository extends JpaRepository<Producto, Long> {

    boolean existsByNombre(String nombre);
    Page<Producto> findAllByEstado(EstadoProducto estado, Pageable pageable);

    /**
     * Obtener todos los productos de una categoría específica:
     * @param nombre
     * @return
     */
    @Meta(comment = "Obtener todos los productos de una categoría específica")
    @Query("SELECT p from Producto p where lower(p.categoriaProducto) = lower(concat('%', :nombre, '%')) ")
    List<Producto> findByNombreContainingAndCategoriaProducto(@Param(value = "nombre") String nombre);

    /**
     * Obtener todos los productos que tienen una promoción activa:
     * @return
     */
    @Query("select distinct p from Producto p inner join p.promociones promo where promo.activa = true")
    List<Producto> findProductsByPromocionActive();

    /**
     * Buscar productos que contengan coincidencia palabras
     * @param nombre
     * @return
     */
    @Query("select p from Producto p where lower(p.nombre) like lower(concat('%', :nombre, '%'))")
    List<Producto> findByProductContainingIgnoreCase(@Param(value = "nombre") String nombre);


    @Query("SELECT i.imagenes FROM Producto i WHERE i.id = ?1")
    List<Image> findAllImagesByProduct(Long id);

}