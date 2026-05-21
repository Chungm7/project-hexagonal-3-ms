package org.pzyko.ejmspedidos.infrastructure.adapters.in.web;

import jakarta.validation.Valid;
import org.pzyko.ejmspedidos.application.dtos.request.PedidoRequestDTO;
import org.pzyko.ejmspedidos.application.dtos.response.PedidoResponseDTO;
import org.pzyko.ejmspedidos.application.ports.in.PedidosUsesCases;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/pedidos")
public class PedidoController {

    private final PedidosUsesCases pedidosUsesCases;

    public PedidoController(PedidosUsesCases pedidosUsesCases) {
        this.pedidosUsesCases = pedidosUsesCases;
    }

    @PostMapping
    public ResponseEntity<PedidoResponseDTO> registrar(@Valid @RequestBody PedidoRequestDTO request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(pedidosUsesCases.crearPedido(request));
    }

}
