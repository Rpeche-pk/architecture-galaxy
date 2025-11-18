package com.lrpa.app.persistance.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@Entity
@Table(name = "detalle_pedido")
public class DetallePedido {

    @EmbeddedId
    private DetallePedidoPK detallePedidoPK;

    private Integer cantidad;

    private BigDecimal total;

    @ManyToOne
    @MapsId(value = "pedidoId")
    @JoinColumn(name = "pedido_id", insertable = false, updatable = false)
    private Pedido pedidoEntity;

    @ManyToOne
    @MapsId(value = "productoId")
    @JoinColumn(name = "producto_id", insertable = false, updatable = false)
    private Producto productoEntity;

}