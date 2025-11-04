package com.tecsup.exam12.repository;

import com.tecsup.exam12.entity.Compra;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface CompraRepository extends JpaRepository<Compra, Long> {
    
    @Query("SELECT c FROM Compra c WHERE c.proveedor.idProveedor = :proveedorId")
    List<Compra> findByProveedorId(@Param("proveedorId") Long proveedorId);
    
    @Query("SELECT c FROM Compra c WHERE c.estado = :estado")
    List<Compra> findByEstado(@Param("estado") Compra.EstadoCompra estado);
    
    @Query("SELECT c FROM Compra c WHERE c.fechaCompra BETWEEN :fechaInicio AND :fechaFin")
    List<Compra> findByFechaCompraBetween(@Param("fechaInicio") LocalDateTime fechaInicio, 
                                         @Param("fechaFin") LocalDateTime fechaFin);
    
    @Query("SELECT SUM(c.total) FROM Compra c WHERE c.fechaCompra BETWEEN :fechaInicio AND :fechaFin AND c.estado = 'RECIBIDA'")
    BigDecimal getTotalComprasPorPeriodo(@Param("fechaInicio") LocalDateTime fechaInicio, 
                                        @Param("fechaFin") LocalDateTime fechaFin);
    
    @Query("SELECT COUNT(c) FROM Compra c WHERE c.estado = 'PENDIENTE'")
    Long countComprasPendientes();
}
