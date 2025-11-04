package com.tecsup.exam12.repository;

import com.tecsup.exam12.entity.AuditLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface AuditLogRepository extends JpaRepository<AuditLog, Long> {
    
    @Query("SELECT a FROM AuditLog a WHERE a.usuario = :usuario ORDER BY a.fechaHora DESC")
    List<AuditLog> findByUsuario(@Param("usuario") String usuario);
    
    @Query("SELECT a FROM AuditLog a WHERE a.entidad = :entidad ORDER BY a.fechaHora DESC")
    List<AuditLog> findByEntidad(@Param("entidad") String entidad);
    
    @Query("SELECT a FROM AuditLog a WHERE a.accion = :accion ORDER BY a.fechaHora DESC")
    List<AuditLog> findByAccion(@Param("accion") String accion);
    
    @Query("SELECT a FROM AuditLog a WHERE a.fechaHora BETWEEN :fechaInicio AND :fechaFin ORDER BY a.fechaHora DESC")
    List<AuditLog> findByFechaHoraBetween(@Param("fechaInicio") LocalDateTime fechaInicio, 
                                         @Param("fechaFin") LocalDateTime fechaFin);
    
    @Query("SELECT a FROM AuditLog a ORDER BY a.fechaHora DESC")
    List<AuditLog> findAllOrderByFechaDesc();
}
