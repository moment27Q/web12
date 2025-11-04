package com.tecsup.exam12.repository;

import com.tecsup.exam12.entity.Insumo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface InsumoRepository extends JpaRepository<Insumo, Long> {
    
    @Query("SELECT i FROM Insumo i WHERE i.estado = 'ACTIVO'")
    List<Insumo> findInsumosActivos();
    
    @Query("SELECT i FROM Insumo i WHERE i.stock <= i.stockMinimo AND i.estado = 'ACTIVO'")
    List<Insumo> findInsumosConStockBajo();
    
    @Query("SELECT i FROM Insumo i WHERE i.nombre LIKE %:nombre% AND i.estado = 'ACTIVO'")
    List<Insumo> findByNombreContaining(@Param("nombre") String nombre);
    
    @Query("SELECT i FROM Insumo i WHERE i.stock > 0 AND i.estado = 'ACTIVO'")
    List<Insumo> findInsumosEnStock();
    
    @Query("SELECT COUNT(i) FROM Insumo i WHERE i.stock <= i.stockMinimo AND i.estado = 'ACTIVO'")
    Long countInsumosConStockBajo();
}
