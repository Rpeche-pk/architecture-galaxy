package com.lrpa.app.controller.dto.requestdto;

import com.lrpa.app.domain.usecase.PedidoService;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;

import java.io.Serializable;
import java.math.BigDecimal;

@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PedidosRequestDto implements Serializable {

    @NotBlank(message = "Este campo no debe consistir solo en espacios en blanco")
    @NotEmpty(message = "Este campo no puede estar vacío.")
    private String direccionEntrega;

    @Min(value = 0,message = "EL precio debe ser número positivo")
    private BigDecimal precioTotal;

}
