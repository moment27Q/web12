package com.tecsup.exam12.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "audit_logs")
public class AuditLog {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private String accion;
    
    @Column(nullable = false)
    private String entidad;
    
    @Column(name = "entidad_id")
    private Long entidadId;
    
    @Column(nullable = false)
    private String usuario;
    
    @Column(nullable = false)
    private LocalDateTime fechaHora = LocalDateTime.now();
    
    @Column(length = 1000)
    private String detalles;
    
    @Column(name = "ip_address")
    private String ipAddress;
    
    // Constructores
    public AuditLog() {}
    
    public AuditLog(String accion, String entidad, Long entidadId, String usuario, String detalles) {
        this.accion = accion;
        this.entidad = entidad;
        this.entidadId = entidadId;
        this.usuario = usuario;
        this.detalles = detalles;
        this.fechaHora = LocalDateTime.now();
    }
    
    // Getters y Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getAccion() {
        return accion;
    }
    
    public void setAccion(String accion) {
        this.accion = accion;
    }
    
    public String getEntidad() {
        return entidad;
    }
    
    public void setEntidad(String entidad) {
        this.entidad = entidad;
    }
    
    public Long getEntidadId() {
        return entidadId;
    }
    
    public void setEntidadId(Long entidadId) {
        this.entidadId = entidadId;
    }
    
    public String getUsuario() {
        return usuario;
    }
    
    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }
    
    public LocalDateTime getFechaHora() {
        return fechaHora;
    }
    
    public void setFechaHora(LocalDateTime fechaHora) {
        this.fechaHora = fechaHora;
    }
    
    public String getDetalles() {
        return detalles;
    }
    
    public void setDetalles(String detalles) {
        this.detalles = detalles;
    }
    
    public String getIpAddress() {
        return ipAddress;
    }
    
    public void setIpAddress(String ipAddress) {
        this.ipAddress = ipAddress;
    }
}
