package org.pzyko.ejmspedidos.application.shared.mapper;

import org.mapstruct.BeanMapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

/**
 * Interfaz genérica para el flujo Web: Request -> Domain -> Response.
 * @param <DOM> Modelo de Dominio
 * @param <DRQ> DTO de entrada (Request)
 * @param <DRE> DTO de salida (Response)
 */
public interface AppMapper<DOM, DRQ, DRE> {

    DOM toDomain(DRQ request);

    DRE toResponse(DOM domain);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateDomain(DRQ request, @MappingTarget DOM domain);
}
