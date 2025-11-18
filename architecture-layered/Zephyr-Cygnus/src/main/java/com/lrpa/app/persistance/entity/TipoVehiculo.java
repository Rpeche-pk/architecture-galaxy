package com.lrpa.app.persistance.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@Entity
@Table(name = "tipo_vehiculo")
public class TipoVehiculo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @Column(nullable = false, length = 65,unique = true)
    private String nombre;

    private String descripcion;

    @OneToMany(mappedBy = "tipoVehiculo")
    private List<Vehiculo> vehiculos= new ArrayList<>();

}