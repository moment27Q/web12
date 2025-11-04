package com.tecsup.exam12.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "ventas")
public class Venta {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotNull(message = "El pedido es obligatorio")
    @OneToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "pedido_id", nullable = false)
    private Pedido pedido;
    
    @NotNull(message = "El cajero es obligatorio")
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "cajero_id", nullable = false)
    private User cajero;
    
    @Column(nullable = false)
    private LocalDateTime fechaVenta = LocalDateTime.now();
    
    @NotNull(message = "El total es obligatorio")
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal total;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private MetodoPago metodoPago;
    
    @Column(precision = 10, scale = 2)
    private BigDecimal montoRecibido;
    
    @Column(precision = 10, scale = 2)
    private BigDecimal cambio;
    
    public enum MetodoPago {
        EFECTIVO, TARJETA_CREDITO, TARJETA_DEBITO, TRANSFERENCIA
    }
    
    // Constructores
    public Venta() {}
    
    public Venta(Pedido pedido, User cajero, BigDecimal total, MetodoPago metodoPago) {
        this.pedido = pedido;
        this.cajero = cajero;
        this.total = total;
        this.metodoPago = metodoPago;
        this.fechaVenta = LocalDateTime.now();
    }
    
    // Getters y Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public Pedido getPedido() {
        return pedido;
    }
    
    public void setPedido(Pedido pedido) {
        this.pedido = pedido;
    }
    
    public User getCajero() {
        return cajero;
    }
    
    public void setCajero(User cajero) {
        this.cajero = cajero;
    }
    
    public LocalDateTime getFechaVenta() {
        return fechaVenta;
    }
    
    public void setFechaVenta(LocalDateTime fechaVenta) {
        this.fechaVenta = fechaVenta;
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
    
    public BigDecimal getMontoRecibido() {
        return montoRecibido;
    }
    
    public void setMontoRecibido(BigDecimal montoRecibido) {
        this.montoRecibido = montoRecibido;
    }
    
    public BigDecimal getCambio() {
        return cambio;
    }
    
    public void setCambio(BigDecimal cambio) {
        this.cambio = cambio;
    }
}
