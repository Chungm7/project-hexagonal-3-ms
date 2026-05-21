package org.pzyko.ejmspedidos.application.mapper;

import org.mapstruct.Mapper;
import org.pzyko.ejmspedidos.application.config.AppMapperConfig;
import org.pzyko.ejmspedidos.application.dtos.request.PedidoRequestDTO;
import org.pzyko.ejmspedidos.application.dtos.response.PedidoResponseDTO;
import org.pzyko.ejmspedidos.application.shared.mapper.AppMapper;
import org.pzyko.ejmspedidos.domain.model.Pedidos;

@Mapper(config = AppMapperConfig.class)
public interface PedidoAppMapper extends AppMapper<Pedidos, PedidoRequestDTO, PedidoResponseDTO> {
}
