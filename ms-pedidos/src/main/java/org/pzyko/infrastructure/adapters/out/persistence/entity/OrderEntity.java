package org.pzyko.infrastructure.adapters.out.persistence.entity;

import io.quarkus.hibernate.reactive.panache.PanacheEntityBase;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "orders")
public class OrderEntity extends PanacheEntityBase {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    @Column(nullable = false)
    public String cliente;

    @Column(nullable = false)
    public String estado;

    @Column(name = "precio_total", precision = 12, scale = 2)
    public BigDecimal precioTotal;

    @Column(name = "fecha_creacion", updatable = false)
    public Instant fechaCreacion;

    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL, orphanRemoval = true)
    public List<OrderDetailEntity> items = new ArrayList<>();
}
