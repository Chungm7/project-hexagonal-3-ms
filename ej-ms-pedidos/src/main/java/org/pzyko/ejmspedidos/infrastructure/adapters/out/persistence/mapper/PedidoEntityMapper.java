package org.pzyko.ejmspedidos.infrastructure.adapters.out.persistence.mapper;

import org.mapstruct.Mapper;
import org.pzyko.ejmspedidos.domain.model.Pedidos;
import org.pzyko.ejmspedidos.infrastructure.adapters.out.persistence.entity.PedidoEntity;
import org.pzyko.ejmspedidos.infrastructure.config.DBMapperConfig;
import org.pzyko.ejmspedidos.infrastructure.shared.mapper.EntityDomainMapper;

@Mapper(config = DBMapperConfig.class)
public interface PedidoEntityMapper extends EntityDomainMapper<PedidoEntity, Pedidos> {
}
