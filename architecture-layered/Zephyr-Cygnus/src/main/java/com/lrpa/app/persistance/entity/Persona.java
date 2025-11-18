package com.lrpa.app.persistance.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@MappedSuperclass
public class Persona {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @Column(length = 220, nullable = false)
    @Pattern(regexp = "^[a-zA-ZÑñ ]+$", message = "No se permite carácteres especiales y números.")
    @NotBlank(message = "Este campo no debe consistir solo en espacios en blanco")
    @NotEmpty(message = "Este campo no puede estar vacío. Ingrese su nombre")
    private String nombre;

    @Column(length =200, nullable = false)
    @Pattern(regexp = "^[a-zA-ZñÑ ]+$", message = "No se permite carácteres especiales y números.")
    @NotBlank(message = "Este campo no debe consistir solo en espacios en blanco")
    @NotEmpty(message = "Este campo no puede estar vacío. Ingrese sus apellidos")
    private String apellido;

    /**
     * OJITO LO DE ABAJO DEBERIA SER EN OTRAS TABLAS NORMALIZADAS
     */
    @Column(nullable = false, length =160, unique = true)
    @NotEmpty(message = "Este campo es requerido.")
    @NotBlank(message = "Este campo no debe consistir solo en espacios en blanco")
    @Pattern(regexp = "^[a-z0-9]+(?!.*(?:\\+{2,}|\\-{2,}|\\.{2,}))(?:[\\.+\\-]{0,1}[a-z0-9])*@gmail\\.com$",message = "Debe ser un correo tipo gmail")
    private String email;

    @Column(name = "celular", length = 12, nullable = false, unique = true)
    @Pattern(regexp = "^[0-9]{9}$", message = "El número de celular debe tener 9 dígitos")
    @NotEmpty(message = "Debe ingresar un número de celular")
    private String celular;

    @Column(name = "direccion", length = 200, nullable = false)
    @NotEmpty(message = "No puede ser vacío. Ingrese una dirección")
    private String direccion;

    @Column(name = "referencia", length = 250)
    private String referencia;

    @Column(name = "distrito", length = 150,nullable = false)
    @NotEmpty(message = "Debe ingresar un distrito")
    private String distrito;



}