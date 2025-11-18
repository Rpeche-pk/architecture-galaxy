package com.lrpa.app.persistance.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.lrpa.app.persistance.entity.audit.Auditable;
import com.lrpa.app.persistance.enums.EstadoPedido;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@Entity
@Table(name = "pedido")
public class Pedido extends Auditable<LocalDateTime> {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @Column(name = "direccion_entrega", nullable = false)
    @NotEmpty(message = "Este campo es requerido.")
    @NotBlank(message = "Este campo no debe consistir solo en espacios en blanco")
    private String direccionEntrega;

    @Column(name = "fecha_pedido")
    //@DateTimeFormat(pattern = "dd/MM/yyyy")
    @Temporal(TemporalType.DATE)
    @JsonFormat(pattern = "dd-MM-yyyy")
    private LocalDate fechaPedido;

    @Column(name = "hora_pedido", columnDefinition = "TIME")
    @Temporal(TemporalType.TIME)
    @JsonFormat(pattern = "HH:mm:ss")
    //@DateTimeFormat(pattern = "HH:mm:ss")
    private LocalTime horaPedido;

    //@Pattern(regexp = "^[a-zA-Z ]+$", message = "No se permite carácteres especiales y números.")
    @Enumerated(EnumType.STRING)
    private EstadoPedido estado;

    private BigDecimal precioTotal;

    @CreatedDate
    private LocalDateTime createdDate;

    @LastModifiedDate
    private LocalDateTime modifiedDate;

    @ManyToOne
    @JoinColumn(name = "metodo_pago_id", insertable = false, updatable = false)
    private MetodoPago metodoPago;

    @ManyToOne
    @JoinColumn(name = "cliente_id", insertable = false, updatable = false)
    private Cliente cliente;

    @ManyToOne
    @JoinColumn(name = "repartidor_id", insertable = false, updatable = false)
    private Repartidor repartidor;

    @OneToMany(mappedBy = "pedidoEntity", fetch = FetchType.EAGER)
    private List<DetallePedido> detallePedidos = new ArrayList<>();


    @PrePersist
    protected void onCreate() {
        this.fechaPedido = LocalDate.now();
        this.horaPedido = LocalTime.now();
    }
}