package org.pzyko.ejmspedidos.domain.service;

import org.pzyko.ejmspedidos.domain.model.Pedidos;

import java.math.BigDecimal;
import java.time.Instant;

public class PedidosDomainService {

    /**
     * Valida las reglas de negocio críticas del pedido.
     * Al ser un servicio de dominio, no depende de ninguna tecnología externa.
     */
    public void validarPedido(Pedidos pedido) {
        // 1. Validación de existencia
        if (pedido == null) {
            throw new IllegalArgumentException("El pedido no puede ser nulo");
        }

        // 2. Validación de atributos requeridos
        if (pedido.cliente == null || pedido.cliente.isBlank()) {
            throw new IllegalArgumentException("El nombre del cliente es obligatorio");
        }

        if (pedido.producto == null || pedido.producto.isBlank()) {
            throw new IllegalArgumentException("El producto no puede ser nulo o vacío");
        }

        // 3. Validación de integridad de negocio (Cantidades y Precios)
        if (pedido.cantidad == null || pedido.cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser mayor a cero");
        }

        if (pedido.precioTotal == null || pedido.precioTotal.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("El precio total debe ser un valor positivo");
        }
    }

    public void registrarPedido(Pedidos pedido) {
        // Aquí podríamos incluir lógica adicional relacionada con el registro del pedido,
        // como enviar notificaciones, actualizar inventarios, etc.
        pedido.estado = "REGISTRADO";
        pedido.fechaCreacion = Instant.now();
    }
}
