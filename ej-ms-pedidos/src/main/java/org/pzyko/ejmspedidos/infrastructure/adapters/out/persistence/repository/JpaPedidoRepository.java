package org.pzyko.ejmspedidos.infrastructure.adapters.out.persistence.repository;

import org.pzyko.ejmspedidos.infrastructure.adapters.out.persistence.entity.PedidoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface JpaPedidoRepository extends JpaRepository<PedidoEntity, Long> {

}
