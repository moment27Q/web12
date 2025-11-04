package com.tecsup.exam12.repository;

import com.tecsup.exam12.entity.Factura;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface FacturaRepository extends JpaRepository<Factura, Long> {
    
    @Query("SELECT f FROM Factura f WHERE f.fechaEmision BETWEEN :fechaInicio AND :fechaFin")
    List<Factura> findByFechaEmisionBetween(@Param("fechaInicio") LocalDateTime fechaInicio, 
                                           @Param("fechaFin") LocalDateTime fechaFin);
    
    @Query("SELECT f FROM Factura f WHERE f.estado = :estado")
    List<Factura> findByEstado(@Param("estado") Factura.EstadoFactura estado);
    
    @Query("SELECT f FROM Factura f WHERE f.metodoPago = :metodoPago")
    List<Factura> findByMetodoPago(@Param("metodoPago") Factura.MetodoPago metodoPago);
    
    @Query("SELECT SUM(f.total) FROM Factura f WHERE f.fechaEmision BETWEEN :fechaInicio AND :fechaFin AND f.estado = 'PAGADO'")
    BigDecimal getTotalFacturasPorPeriodo(@Param("fechaInicio") LocalDateTime fechaInicio, 
                                         @Param("fechaFin") LocalDateTime fechaFin);
    
    @Query("SELECT COUNT(f) FROM Factura f WHERE CAST(f.fechaEmision AS date) = CURRENT_DATE AND f.estado = 'PAGADO'")
    Long countFacturasHoy();
    
    @Query("SELECT f FROM Factura f WHERE f.pedido.cliente.idCliente = :clienteId")
    List<Factura> findByClienteId(@Param("clienteId") Long clienteId);
}
