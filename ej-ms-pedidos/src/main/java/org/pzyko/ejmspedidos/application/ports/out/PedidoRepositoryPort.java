package org.pzyko.ejmspedidos.application.ports.out;

import org.pzyko.ejmspedidos.domain.model.Pedidos;

public interface PedidoRepositoryPort {
    Pedidos guardar(Pedidos pedido);
}
