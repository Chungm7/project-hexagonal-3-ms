package org.pzyko.ejmspedidos.application.usescases;

import org.pzyko.ejmspedidos.application.dtos.request.PedidoRequestDTO;
import org.pzyko.ejmspedidos.application.dtos.response.PedidoResponseDTO;
import org.pzyko.ejmspedidos.application.mapper.PedidoAppMapper;
import org.pzyko.ejmspedidos.application.ports.in.PedidosUsesCases;
import org.pzyko.ejmspedidos.application.ports.out.PedidoRepositoryPort;
import org.pzyko.ejmspedidos.domain.model.Pedidos;
import org.pzyko.ejmspedidos.domain.service.PedidosDomainService;

public class PedidosUseCase implements PedidosUsesCases {

    private final PedidosDomainService pedidosDomainService;
    private final PedidoRepositoryPort pedidoRepositoryPort;
    private final PedidoAppMapper pedidoAppMapper;

    public PedidosUseCase(PedidosDomainService pedidosDomainService, PedidoRepositoryPort pedidoRepositoryPort, PedidoAppMapper pedidoAppMapper) {
        this.pedidosDomainService = pedidosDomainService;
        this.pedidoRepositoryPort = pedidoRepositoryPort;
        this.pedidoAppMapper = pedidoAppMapper;
    }

    @Override
    public PedidoResponseDTO crearPedido(PedidoRequestDTO requestDTO) {
        // 1. Mapeamos una sola vez y guardamos la referencia en 'pedido'
        Pedidos pedido = pedidoAppMapper.toDomain(requestDTO);

        pedidosDomainService.registrarPedido(pedido);
        pedidosDomainService.validarPedido(pedido);
        // 2. Guardamos el pedido y obtenemos la entidad resultante con ID generado
        Pedidos pedidoGuardado = pedidoRepositoryPort.guardar(pedido);
        // 3. Mapeamos la entidad guardada a DTO para la respuesta
        return pedidoAppMapper.toResponse(pedidoGuardado);
    }
}
