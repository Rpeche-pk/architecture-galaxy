package com.lrpa.app.persistance.entity;

import com.google.common.base.Strings;
import com.lrpa.app.controller.dto.requestdto.ProductoDto;
import com.lrpa.app.persistance.entity.audit.Auditable;
import com.lrpa.app.persistance.entity.entiylistener.ProductoListener;
import com.lrpa.app.persistance.enums.EstadoProducto;
import com.lrpa.app.utils.Utility;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.Where;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Predicate;

@Getter
@Setter
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "producto")
@SQLDelete(sql = "UPDATE producto SET enabled = FALSE WHERE id = ?")
@Where(clause = "enabled = TRUE")
@EntityListeners(ProductoListener.class)
public class Producto extends Auditable<LocalDateTime> {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @Column(length = 100)
    private String nombre;

    private String descripcion;

    @Column(nullable = false, columnDefinition = "DECIMAL(6,2)")
    private BigDecimal precio;
    //@Enumerated(value = EnumType.STRING)
    @Column(length = 25)
    @Enumerated(value = EnumType.STRING)
    private EstadoProducto estado;

    @Column(name = "enabled") // ? otra manera de establecer el estado -> columnDefinition = "boolean default true")
    private boolean status;

    @ManyToOne(cascade = CascadeType.MERGE, fetch = FetchType.LAZY)
    @JoinColumn(name = "categoria_producto_id") // insertable = false, updatable = false
    private CategoriaProducto categoriaProducto;

    @OneToMany(mappedBy = "productoEntity", fetch = FetchType.EAGER)
    private List<DetallePedido> detallePedidos;

    @OneToMany(mappedBy = "producto", fetch = FetchType.EAGER)
    private List<Promocion> promociones;

    @OneToMany(cascade = CascadeType.ALL)
    @JoinColumn(name = "producto_id") // Nombre de la columna en la tabla de Image que referencia al producto
    private List<Image> imagenes = new ArrayList<>();

    public Predicate<Producto> isAvailable() {
        return producto -> Objects.equals(producto.getEstado().getStateDescription(), EstadoProducto.AVAILABLE.getStateDescription());
    }

    public Producto updateProducto(ProductoDto productUpdateDto) {
        if (!Strings.isNullOrEmpty(productUpdateDto.getNombre())) this.setNombre(productUpdateDto.getNombre().strip());
        if (Objects.nonNull(productUpdateDto.getPrecio())) this.setPrecio(productUpdateDto.getPrecio());
        if (!Strings.isNullOrEmpty(productUpdateDto.getDescripcion())) this.setDescripcion(productUpdateDto.getDescripcion().strip());
        if (!Strings.isNullOrEmpty(productUpdateDto.getEstado())) this.setEstado(Utility.convertStringByEnum(productUpdateDto.getEstado().strip()));
        return this;
    }

}