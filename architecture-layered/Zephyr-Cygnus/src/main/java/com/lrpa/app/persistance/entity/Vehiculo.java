package com.lrpa.app.persistance.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "vehiculo")
public class Vehiculo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @Column(nullable = false, length = 9,unique = true)
    @NotEmpty(message = "Este campo no debe ser vacío")
    @NotBlank(message = "Este campo no debe consistir solo en espacios en blanco")
    private String placa;

    @Column(length = 25)
    private String marca;

    @Column(length = 25)
    private String modelo;

    @Column(length = 8)
    @Pattern(regexp = "^(19|20)\\d{2}$", message = "Ingrese un año válido comprendido entre 1900-2099")
    private String anio;

    @ManyToOne
    @JoinColumn(name = "repartidor_id", insertable = false, updatable = false)
    private Repartidor repartidor;

    @ManyToOne
    @JoinColumn(name = "tipo_vehiculo_id", insertable = false, updatable = false)
    private TipoVehiculo tipoVehiculo;

}