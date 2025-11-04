package com.tecsup.exam12.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Set;

@Entity
@Table(name = "facturas")
public class Factura {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_factura")
    private Long idFactura;
    
    @NotNull(message = "El pedido es obligatorio")
    @OneToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "id_pedido", nullable = false)
    private Pedido pedido;
    
    @Column(name = "fecha_emision", nullable = false)
    private LocalDateTime fechaEmision = LocalDateTime.now();
    
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal total = BigDecimal.ZERO;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "metodo_pago", nullable = false)
    private MetodoPago metodoPago;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EstadoFactura estado = EstadoFactura.PENDIENTE;
    
    @OneToMany(mappedBy = "factura", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private Set<DetalleFactura> detalles;
    
    public enum MetodoPago {
        EFECTIVO, TARJETA, YAPE
    }
    
    public enum EstadoFactura {
        PENDIENTE, PAGADO, ANULADO
    }
    
    // Constructores
    public Factura() {}
    
    public Factura(Pedido pedido, MetodoPago metodoPago) {
        this.pedido = pedido;
        this.metodoPago = metodoPago;
        this.fechaEmision = LocalDateTime.now();
        this.total = pedido.getTotal();
        this.estado = EstadoFactura.PENDIENTE;
    }
    
    // Métodos de negocio
    public void calcularTotal() {
        if (detalles != null) {
            total = detalles.stream()
                    .map(DetalleFactura::getMonto)
                    .reduce(BigDecimal.ZERO, BigDecimal::add);
        }
    }
    
    public String getNumeroFactura() {
        return String.format("F%06d", idFactura);
    }
    
    // Getters y Setters
    public Long getIdFactura() {
        return idFactura;
    }
    
    public void setIdFactura(Long idFactura) {
        this.idFactura = idFactura;
    }
    
    public Pedido getPedido() {
        return pedido;
    }
    
    public void setPedido(Pedido pedido) {
        this.pedido = pedido;
    }
    
    public LocalDateTime getFechaEmision() {
        return fechaEmision;
    }
    
    public void setFechaEmision(LocalDateTime fechaEmision) {
        this.fechaEmision = fechaEmision;
    }
    
    public BigDecimal getTotal() {
        return total;
    }
    
    public void setTotal(BigDecimal total) {
        this.total = total;
    }
    
    public MetodoPago getMetodoPago() {
        return metodoPago;
    }
    
    public void setMetodoPago(MetodoPago metodoPago) {
        this.metodoPago = metodoPago;
    }
    
    public EstadoFactura getEstado() {
        return estado;
    }
    
    public void setEstado(EstadoFactura estado) {
        this.estado = estado;
    }
    
    public Set<DetalleFactura> getDetalles() {
        return detalles;
    }
    
    public void setDetalles(Set<DetalleFactura> detalles) {
        this.detalles = detalles;
    }
}
