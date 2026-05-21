package org.pzyko.ejmspedidos.infrastructure.adapters.out.persistence;

import org.pzyko.ejmspedidos.application.ports.out.PedidoRepositoryPort;
import org.pzyko.ejmspedidos.domain.model.Pedidos;
import org.pzyko.ejmspedidos.infrastructure.adapters.out.persistence.entity.PedidoEntity;
import org.pzyko.ejmspedidos.infrastructure.adapters.out.persistence.mapper.PedidoEntityMapper;
import org.pzyko.ejmspedidos.infrastructure.adapters.out.persistence.repository.JpaPedidoRepository;
import org.springframework.stereotype.Component;

@Component
public class PedidoPersistenceAdapter implements PedidoRepositoryPort {

    private final JpaPedidoRepository jpaPedidoRepository;
    private final PedidoEntityMapper pedidoEntityMapper;

    public PedidoPersistenceAdapter(JpaPedidoRepository jpaPedidoRepository, PedidoEntityMapper pedidoEntityMapper) {
        this.jpaPedidoRepository = jpaPedidoRepository;
        this.pedidoEntityMapper = pedidoEntityMapper;
    }

    @Override
    public Pedidos guardar(Pedidos pedido) {
        PedidoEntity pedidoEntity = pedidoEntityMapper.toEntityModel(pedido);
        PedidoEntity pedidoGuardado = jpaPedidoRepository.save(pedidoEntity);
        return pedidoEntityMapper.toDomainModel(pedidoGuardado);
    }
}
