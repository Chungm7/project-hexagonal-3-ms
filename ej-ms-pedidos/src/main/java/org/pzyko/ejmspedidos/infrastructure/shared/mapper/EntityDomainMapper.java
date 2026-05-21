package org.pzyko.ejmspedidos.infrastructure.shared.mapper;

import org.mapstruct.BeanMapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

/**
 * Interfaz genérica para mapear entre entidades y modelos de dominio de forma bidireccional.
 *
 * @param <E> Tipo de la entidad
 * @param <D> Tipo del modelo de dominio
 */
public interface EntityDomainMapper<E, D> {
    D toDomainModel(E entity);

    E toEntityModel(D domain);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateFromDomain(D domain, @MappingTarget E entity);

}
