package com.lrpa.app.persistance.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@Table(name = "chat_bot")
public class ChatBot {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @Column(name = "mensaje_cliente", columnDefinition = "TEXT")
    private String mensajeCliente;

    @Column(name = "respuesta_bot", columnDefinition = "TEXT")
    private String respuestaBot;

    //@DateTimeFormat(pattern = "dd/MM/yyyy HH:mm:ss")
    @JsonFormat(pattern="dd-MM-yyyy HH:mm:ss")
    private LocalDateTime fecha_registro;

    @JsonIgnoreProperties(value = {"chatBot","hibernateLazyInitializer","handler"}, allowSetters = true )
    @ManyToOne(fetch = FetchType.LAZY)
    private Cliente cliente;

    @PrePersist
    protected void onCreate() {
        this.fecha_registro = LocalDateTime.now();
    }

}