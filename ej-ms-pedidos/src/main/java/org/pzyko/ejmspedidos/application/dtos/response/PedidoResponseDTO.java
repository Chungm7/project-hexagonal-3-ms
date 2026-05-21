package org.pzyko.ejmspedidos.application.dtos.response;

import java.time.Instant;

public record PedidoResponseDTO(
        Long id,
        String cliente,
        String producto,
        String estado,
        Instant fechaCreacion
) {
}
