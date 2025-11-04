package com.tecsup.exam12.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.util.Set;

@Entity
@Table(name = "insumos")
public class Insumo {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_insumo")
    private Long idInsumo;
    
    @NotBlank(message = "El nombre del insumo es obligatorio")
    @Column(nullable = false, length = 100)
    private String nombre;
    
    @NotBlank(message = "La unidad de medida es obligatoria")
    @Column(name = "unidad_medida", nullable = false, length = 20)
    private String unidadMedida;
    
    @NotNull(message = "El stock es obligatorio")
    @Min(value = 0, message = "El stock no puede ser negativo")
    @Column(nullable = false)
    private Integer stock;
    
    @NotNull(message = "El stock mínimo es obligatorio")
    @Min(value = 0, message = "El stock mínimo no puede ser negativo")
    @Column(name = "stock_minimo", nullable = false)
    private Integer stockMinimo;
    
    @NotNull(message = "El precio de compra es obligatorio")
    @DecimalMin(value = "0.01", message = "El precio de compra debe ser mayor a 0")
    @Column(name = "precio_compra", nullable = false, precision = 10, scale = 2)
    private BigDecimal precioCompra;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EstadoInsumo estado = EstadoInsumo.ACTIVO;
    
    // Relaciones comentadas temporalmente
    // @OneToMany(mappedBy = "insumo", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    // private Set<PlatoInsumo> platoInsumos;
    
    // @OneToMany(mappedBy = "insumo", fetch = FetchType.LAZY)
    // private Set<DetalleCompra> detallesCompra;
    
    public enum EstadoInsumo {
        ACTIVO, INACTIVO
    }
    
    // Constructores
    public Insumo() {}
    
    public Insumo(String nombre, String unidadMedida, Integer stock, Integer stockMinimo, BigDecimal precioCompra) {
        this.nombre = nombre;
        this.unidadMedida = unidadMedida;
        this.stock = stock;
        this.stockMinimo = stockMinimo;
        this.precioCompra = precioCompra;
        this.estado = EstadoInsumo.ACTIVO;
    }
    
    // Métodos de negocio
    public boolean tieneStockBajo() {
        return stock <= stockMinimo;
    }
    
    public void reducirStock(Integer cantidad) {
        if (stock >= cantidad) {
            this.stock -= cantidad;
        } else {
            throw new RuntimeException("Stock insuficiente para el insumo: " + nombre);
        }
    }
    
    public void aumentarStock(Integer cantidad) {
        this.stock += cantidad;
    }
    
    // Getters y Setters
    public Long getIdInsumo() {
        return idInsumo;
    }
    
    public void setIdInsumo(Long idInsumo) {
        this.idInsumo = idInsumo;
    }
    
    public String getNombre() {
        return nombre;
    }
    
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    
    public String getUnidadMedida() {
        return unidadMedida;
    }
    
    public void setUnidadMedida(String unidadMedida) {
        this.unidadMedida = unidadMedida;
    }
    
    public Integer getStock() {
        return stock;
    }
    
    public void setStock(Integer stock) {
        this.stock = stock;
    }
    
    public Integer getStockMinimo() {
        return stockMinimo;
    }
    
    public void setStockMinimo(Integer stockMinimo) {
        this.stockMinimo = stockMinimo;
    }
    
    public BigDecimal getPrecioCompra() {
        return precioCompra;
    }
    
    public void setPrecioCompra(BigDecimal precioCompra) {
        this.precioCompra = precioCompra;
    }
    
    public EstadoInsumo getEstado() {
        return estado;
    }
    
    public void setEstado(EstadoInsumo estado) {
        this.estado = estado;
    }
    
    // Getters y setters comentados temporalmente
    // public Set<PlatoInsumo> getPlatoInsumos() {
    //     return platoInsumos;
    // }
    
    // public void setPlatoInsumos(Set<PlatoInsumo> platoInsumos) {
    //     this.platoInsumos = platoInsumos;
    // }
    
    // public Set<DetalleCompra> getDetallesCompra() {
    //     return detallesCompra;
    // }
    
    // public void setDetallesCompra(Set<DetalleCompra> detallesCompra) {
    //     this.detallesCompra = detallesCompra;
    // }
}
