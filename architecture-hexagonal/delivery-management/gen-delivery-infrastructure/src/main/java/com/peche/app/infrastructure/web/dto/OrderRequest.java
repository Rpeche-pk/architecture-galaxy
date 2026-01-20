package com.peche.app.infrastructure.web.dto;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrderRequest {

    @NotNull(message = "El ID del cliente es obligatorio")
    private Long customerId;

    @NotNull(message = "El ID de la dirección de entrega es obligatorio")
    private Long deliveryAddressId;

    @NotEmpty(message = "La orden debe tener al menos un item")
    private List<OrderItemRequest> items;

    @NotNull(message = "El costo de envío es obligatorio")
    @DecimalMin(value = "0.0", inclusive = true, message = "El costo de envío no puede ser negativo")
    private BigDecimal deliveryFee;

    @NotBlank(message = "El método de pago es obligatorio")
    private String paymentMethod;

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class OrderItemRequest {

        @NotNull(message = "El ID del producto es obligatorio")
        private Long productId;

        @NotNull(message = "La cantidad es obligatoria")
        @Min(value = 1, message = "La cantidad debe ser al menos 1")
        private Integer quantity;
    }
}
