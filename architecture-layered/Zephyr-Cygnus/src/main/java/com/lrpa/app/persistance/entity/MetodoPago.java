package com.lrpa.app.persistance.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@Entity
@Table(name = "metodo_pago")
public class MetodoPago {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @Column(length =60, nullable = false)
    @Pattern(regexp = "^[a-zA-Z ]+$", message = "No se permite carácteres especiales y números.")
    @NotBlank(message = "Este campo no debe consistir solo en espacios en blanco")
    @NotEmpty(message = "Este campo no puede estar vacío.")
    private String tipoPago;

    @JsonIgnoreProperties(value = {"hibernateLazyInitializer","handler"})
    @OneToMany(mappedBy = "metodoPago", fetch = FetchType.LAZY)
    private List<Pedido> pedidos= new ArrayList<>();
}