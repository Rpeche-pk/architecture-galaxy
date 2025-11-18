package com.lrpa.app.persistance.entity;

import com.lrpa.app.persistance.entity.audit.Auditable;
import jakarta.persistence.*;
import jakarta.validation.constraints.Digits;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@Table(name = "promocion")
public class Promocion extends Auditable<LocalDateTime> {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    //@Temporal(TemporalType.TIMESTAMP)
    @Column(columnDefinition = "TIMESTAMP")
    private LocalDateTime fechaInicio;

    @Column(columnDefinition = "TIMESTAMP")
    private LocalDateTime fechaFin;

    @Digits(integer = 3, fraction = 2)
    @Column(columnDefinition = "DECIMAL(3,2)")
    private Double descuento;

    private Boolean activa;

    @ManyToOne
    private Producto producto;

    @PrePersist
    public void onCreated() {
        this.activa= true;
    }
}