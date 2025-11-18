package com.lrpa.app.persistance.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import lombok.Getter;
import lombok.Setter;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@Entity
@Table(name = "repartidor")
public class Repartidor extends Persona {

    @Column(nullable = false, unique = true,length = 9)
    @Pattern(regexp = "^[0-9]{8}$" , message = "El número de DNI debe tener 8 dígitos.")
    @NotEmpty(message = "Este campo no debe ser vacío")
    @NotBlank(message = "Este campo no debe consistir solo en espacios en blanco")
    private String dni;

    @Column(nullable = false)
    private Boolean estado;

    //@CreationTimestamp para crear la fecha cuando ingresen una propiedad
    //@DateTimeFormat(pattern = "dd/MM/yyyy HH:mm:ss")
    //@Temporal(TemporalType.TIMESTAMP)
    @Column(columnDefinition = "TIMESTAMP")
    private LocalDateTime fecha_registro;

    @OneToMany(mappedBy = "repartidor", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Vehiculo> vehiculos=new ArrayList<>();

    @OneToMany(mappedBy = "repartidor")
    private List<Pedido> pedidos=new ArrayList<>();
    @PrePersist
    protected void onCreate() {
        this.fecha_registro= LocalDateTime.now();
        this.estado=true;
    }
}