package com.tecsup.exam12.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Set;

@Entity
@Table(name = "compras")
public class Compra {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_compra")
    private Long idCompra;
    
    @NotNull(message = "El proveedor es obligatorio")
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "id_proveedor", nullable = false)
    private Proveedor proveedor;
    
    @Column(name = "fecha_compra", nullable = false)
    private LocalDateTime fechaCompra = LocalDateTime.now();
    
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal total = BigDecimal.ZERO;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EstadoCompra estado = EstadoCompra.PENDIENTE;
    
    @OneToMany(mappedBy = "compra", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private Set<DetalleCompra> detalles;
    
    public enum EstadoCompra {
        PENDIENTE, RECIBIDA, CANCELADA
    }
    
    // Constructores
    public Compra() {}
    
    public Compra(Proveedor proveedor) {
        this.proveedor = proveedor;
        this.fechaCompra = LocalDateTime.now();
        this.total = BigDecimal.ZERO;
        this.estado = EstadoCompra.PENDIENTE;
    }
    
    // Métodos de negocio
    public void calcularTotal() {
        if (detalles != null) {
            total = detalles.stream()
                    .map(DetalleCompra::getSubtotal)
                    .reduce(BigDecimal.ZERO, BigDecimal::add);
        }
    }
    
    // Getters y Setters
    public Long getIdCompra() {
        return idCompra;
    }
    
    public void setIdCompra(Long idCompra) {
        this.idCompra = idCompra;
    }
    
    public Proveedor getProveedor() {
        return proveedor;
    }
    
    public void setProveedor(Proveedor proveedor) {
        this.proveedor = proveedor;
    }
    
    public LocalDateTime getFechaCompra() {
        return fechaCompra;
    }
    
    public void setFechaCompra(LocalDateTime fechaCompra) {
        this.fechaCompra = fechaCompra;
    }
    
    public BigDecimal getTotal() {
        return total;
    }
    
    public void setTotal(BigDecimal total) {
        this.total = total;
    }
    
    public EstadoCompra getEstado() {
        return estado;
    }
    
    public void setEstado(EstadoCompra estado) {
        this.estado = estado;
    }
    
    public Set<DetalleCompra> getDetalles() {
        return detalles;
    }
    
    public void setDetalles(Set<DetalleCompra> detalles) {
        this.detalles = detalles;
    }
}
