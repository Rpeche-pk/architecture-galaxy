package com.lrpa.app.persistance.entity;

import com.lrpa.app.controller.dto.requestdto.CategoriaDto;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.springframework.util.StringUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Getter
@Setter
@Entity
@Table(name = "categoria_producto")
public class CategoriaProducto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;
    @Column(unique = true, length = 200)
    private String nombre;
    private String descripcion;
    /*@OneToMany(mappedBy = "categoriaProducto")
    private List<Producto> productos = new ArrayList<>();*/

    public CategoriaProducto updateCategoria(CategoriaDto categoriaDto){
        if (!StringUtils.hasText(categoriaDto.getNombre()) || Objects.nonNull(categoriaDto.getNombre())) this.setNombre(categoriaDto.getNombre().strip());
        if (Objects.nonNull(categoriaDto.getDescripcion())) this.setDescripcion(categoriaDto.getDescripcion());
        return this;
    }
}