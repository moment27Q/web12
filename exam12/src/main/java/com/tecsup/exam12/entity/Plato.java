package com.tecsup.exam12.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.util.Set;

@Entity
@Table(name = "platos")
public class Plato {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_plato")
    private Long idPlato;
    
    @NotBlank(message = "El nombre del plato es obligatorio")
    @Column(nullable = false, length = 100)
    private String nombre;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TipoPlato tipo;
    
    @NotNull(message = "El precio es obligatorio")
    @DecimalMin(value = "0.01", message = "El precio debe ser mayor a 0")
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal precio;
    
    @Column(length = 500)
    private String descripcion;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EstadoPlato estado = EstadoPlato.ACTIVO;
    
    // Relaciones comentadas temporalmente para evitar errores de mapeo
    // @OneToMany(mappedBy = "plato", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    // private Set<PlatoInsumo> platoInsumos;
    
    // @OneToMany(mappedBy = "plato", fetch = FetchType.LAZY)
    // private Set<DetallePedido> detallesPedido;
    
    public enum TipoPlato {
        ENTRADA, FONDO, POSTRE, BEBIDA
    }
    
    public enum EstadoPlato {
        ACTIVO, INACTIVO
    }
    
    // Constructores
    public Plato() {}
    
    public Plato(String nombre, TipoPlato tipo, BigDecimal precio, String descripcion) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.precio = precio;
        this.descripcion = descripcion;
        this.estado = EstadoPlato.ACTIVO;
    }
    
    // Getters y Setters
    public Long getIdPlato() {
        return idPlato;
    }
    
    public void setIdPlato(Long idPlato) {
        this.idPlato = idPlato;
    }
    
    public String getNombre() {
        return nombre;
    }
    
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    
    public TipoPlato getTipo() {
        return tipo;
    }
    
    public void setTipo(TipoPlato tipo) {
        this.tipo = tipo;
    }
    
    public BigDecimal getPrecio() {
        return precio;
    }
    
    public void setPrecio(BigDecimal precio) {
        this.precio = precio;
    }
    
    public String getDescripcion() {
        return descripcion;
    }
    
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
    
    public EstadoPlato getEstado() {
        return estado;
    }
    
    public void setEstado(EstadoPlato estado) {
        this.estado = estado;
    }
    
    // Getters y setters comentados temporalmente
    // public Set<PlatoInsumo> getPlatoInsumos() {
    //     return platoInsumos;
    // }
    
    // public void setPlatoInsumos(Set<PlatoInsumo> platoInsumos) {
    //     this.platoInsumos = platoInsumos;
    // }
    
    // public Set<DetallePedido> getDetallesPedido() {
    //     return detallesPedido;
    // }
    
    // public void setDetallesPedido(Set<DetallePedido> detallesPedido) {
    //     this.detallesPedido = detallesPedido;
    // }
}
