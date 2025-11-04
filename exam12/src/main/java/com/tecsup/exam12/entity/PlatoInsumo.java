package com.tecsup.exam12.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;

@Entity
@Table(name = "plato_insumos")
public class PlatoInsumo {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_plato_insumo")
    private Long idPlatoInsumo;
    
    @NotNull(message = "El plato es obligatorio")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_plato", nullable = false)
    private Plato plato;
    
    @NotNull(message = "El insumo es obligatorio")
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "id_insumo", nullable = false)
    private Insumo insumo;
    
    @NotNull(message = "La cantidad usada es obligatoria")
    @DecimalMin(value = "0.01", message = "La cantidad usada debe ser mayor a 0")
    @Column(name = "cantidad_usada", nullable = false, precision = 10, scale = 3)
    private BigDecimal cantidadUsada;
    
    // Constructores
    public PlatoInsumo() {}
    
    public PlatoInsumo(Plato plato, Insumo insumo, BigDecimal cantidadUsada) {
        this.plato = plato;
        this.insumo = insumo;
        this.cantidadUsada = cantidadUsada;
    }
    
    // Getters y Setters
    public Long getIdPlatoInsumo() {
        return idPlatoInsumo;
    }
    
    public void setIdPlatoInsumo(Long idPlatoInsumo) {
        this.idPlatoInsumo = idPlatoInsumo;
    }
    
    public Plato getPlato() {
        return plato;
    }
    
    public void setPlato(Plato plato) {
        this.plato = plato;
    }
    
    public Insumo getInsumo() {
        return insumo;
    }
    
    public void setInsumo(Insumo insumo) {
        this.insumo = insumo;
    }
    
    public BigDecimal getCantidadUsada() {
        return cantidadUsada;
    }
    
    public void setCantidadUsada(BigDecimal cantidadUsada) {
        this.cantidadUsada = cantidadUsada;
    }
}
