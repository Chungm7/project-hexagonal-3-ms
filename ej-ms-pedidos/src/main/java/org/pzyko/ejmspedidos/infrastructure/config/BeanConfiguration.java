package org.pzyko.ejmspedidos.infrastructure.config;

import org.mapstruct.factory.Mappers;
import org.pzyko.ejmspedidos.application.mapper.PedidoAppMapper;
import org.pzyko.ejmspedidos.application.ports.out.PedidoRepositoryPort;
import org.pzyko.ejmspedidos.application.usescases.PedidosUseCase;
import org.pzyko.ejmspedidos.domain.service.PedidosDomainService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BeanConfiguration {

    @Bean
    public PedidosDomainService pedidosDomainService() {
        return new PedidosDomainService();
    }
    // Definimos el Bean del Mapper manualmente (ya que no tiene @Component)
    @Bean
    public PedidoAppMapper pedidoAppMapper() {
        return Mappers.getMapper(PedidoAppMapper.class);
    }

    @Bean
    public PedidosUseCase pedidosUseCase(
            PedidosDomainService domainService,
            PedidoRepositoryPort repositoryPort,
            PedidoAppMapper appMapper) {

        // Ahora pasamos las dependencias requeridas al constructor
        return new PedidosUseCase(domainService, repositoryPort, appMapper);
    }
}
