package com.lrpa.app.persistance.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@Entity
@Table(name = "empresa")
public class Empresa {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @Column(name = "nombre", nullable = false, length = 120)
    @JdbcTypeCode(SqlTypes.VARCHAR)
    private String nombre;

    @Column(name = "ruc", nullable = false, unique = true, length = 12)
    private String ruc;

    @Column(name = "direccion", length = 200)
    private String direccion;

    @Column(name = "email", unique = true, length = 50)
    private String email;

    @Column(name = "web")
    private String web;

    @Column(name = "localizacion")
    private String localizacion;

    @Column(columnDefinition = "DECIMAL(3,2)")
    private Double igv;

    @OneToMany
    @JoinColumn(name = "empresa_id")
    private List<Pedido> pedidos = new ArrayList<>();

}