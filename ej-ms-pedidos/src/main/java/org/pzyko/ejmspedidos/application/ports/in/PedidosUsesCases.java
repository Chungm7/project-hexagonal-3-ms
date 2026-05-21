package org.pzyko.ejmspedidos.application.ports.in;

import org.pzyko.ejmspedidos.application.dtos.request.PedidoRequestDTO;
import org.pzyko.ejmspedidos.application.dtos.response.PedidoResponseDTO;

public interface PedidosUsesCases {
    PedidoResponseDTO crearPedido(PedidoRequestDTO requestDTO);
}
