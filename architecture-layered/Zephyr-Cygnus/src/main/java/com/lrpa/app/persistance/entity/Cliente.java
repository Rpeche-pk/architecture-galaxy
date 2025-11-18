package com.lrpa.app.persistance.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.google.common.base.Strings;
import com.lrpa.app.controller.dto.requestdto.ClienteUpdateDto;
import com.lrpa.app.persistance.entity.audit.Auditable;
import com.lrpa.app.persistance.entity.entiylistener.ClienteListener;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Getter
@Setter
@Entity
@Table(name = "cliente")
@NoArgsConstructor
@EntityListeners(ClienteListener.class)
public class Cliente extends Persona{

    //@CreationTimestamp para crear la fecha cuando ingresen una propiedad
    //@DateTimeFormat(pattern = "dd/MM/yyyy HH:mm:ss")
    @Column(columnDefinition = "TIMESTAMP")
    @JsonFormat(pattern = "dd-MM-yyyy HH:mm:ss")
    private LocalDateTime fecha_registro;

    @Column(columnDefinition = "TIMESTAMP")
    @JsonFormat(pattern = "dd-MM-yyyy HH:mm:ss")
    private LocalDateTime fecha_update;

    @Column(nullable = false)
    private Boolean estado;

    private String token;

    private Date expiracion_token;

    @JsonIgnoreProperties(value = {"cliente", "hibernateLazyInitializer", "handler"}, allowSetters = true)
    @OneToMany(fetch = FetchType.LAZY, mappedBy = "cliente")
    private List<ChatBot> chatBot;

    @OneToMany(mappedBy = "cliente", fetch = FetchType.EAGER)
    private List<Pedido> pedidos = new ArrayList<>();

    public void setChatBot(List<ChatBot> msg) {
        this.chatBot = msg;
        chatBot.forEach(message -> message.setCliente(this));
    }

    public Cliente updateCliente(ClienteUpdateDto modifyCustomer) {
        if (!Strings.isNullOrEmpty(modifyCustomer.getNombre())) this.setNombre(modifyCustomer.getNombre().strip());
        if (!Strings.isNullOrEmpty(modifyCustomer.getApellido())) this.setApellido(modifyCustomer.getApellido().strip());
        if (!Strings.isNullOrEmpty(modifyCustomer.getCelular())) this.setCelular(modifyCustomer.getCelular().strip());
        if (!Strings.isNullOrEmpty(modifyCustomer.getEmail())) this.setEmail(modifyCustomer.getEmail().strip());
        if (!Strings.isNullOrEmpty(modifyCustomer.getDistrito())) this.setDistrito(modifyCustomer.getDistrito().strip());
        if (!Strings.isNullOrEmpty(modifyCustomer.getReferencia())) this.setReferencia(modifyCustomer.getReferencia().strip());
        return this;
        //Preconditions.checkNotNull(modifyCustomer.getNombre(), "El objeto no puede ser nulo");
    }
}