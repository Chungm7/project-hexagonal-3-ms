package org.pzyko.ejmspedidos.application.dtos.request;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public record PedidoRequestDTO(
        @NotBlank(message = "El nombre del cliente no puede estar vacío")
        @Size(min = 3, max = 100, message = "El nombre del cliente debe tener entre 3 y 100 caracteres")
        String cliente,

        @NotBlank(message = "El producto es obligatorio")
        String producto,

        @NotNull(message = "La cantidad es obligatoria")
        @Min(value = 1, message = "La cantidad mínima debe ser 1")
        Integer cantidad,

        @NotNull(message = "El precio total es obligatorio")
        @DecimalMin(value = "0.01", message = "El precio debe ser mayor a cero")
        BigDecimal precioTotal
) {
}
