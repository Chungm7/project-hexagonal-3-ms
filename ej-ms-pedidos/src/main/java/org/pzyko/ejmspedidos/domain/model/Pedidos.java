package org.pzyko.ejmspedidos.domain.model;

import java.math.BigDecimal;
import java.time.Instant;

public class Pedidos {

    public Long id;
    public String cliente;
    public String producto;
    public Integer cantidad;
    public BigDecimal precioTotal;
    public String estado;
    public Instant fechaCreacion;

    public Pedidos() {
    }

    public Long getId() {
        return id;
    }

    public String getCliente() {
        return cliente;
    }

    public String getProducto() {
        return producto;
    }

    public Integer getCantidad() {
        return cantidad;
    }

    public BigDecimal getPrecioTotal() {
        return precioTotal;
    }

    public String getEstado() {
        return estado;
    }

    public Instant getFechaCreacion() {
        return fechaCreacion;
    }
}
