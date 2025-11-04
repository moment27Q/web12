package com.tecsup.exam12.repository;

import com.tecsup.exam12.entity.Plato;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PlatoRepository extends JpaRepository<Plato, Long> {
    
    @Query("SELECT p FROM Plato p WHERE p.estado = 'ACTIVO'")
    List<Plato> findPlatosActivos();
    
    @Query("SELECT p FROM Plato p WHERE p.tipo = :tipo AND p.estado = 'ACTIVO'")
    List<Plato> findByTipo(@Param("tipo") Plato.TipoPlato tipo);
    
    @Query("SELECT p FROM Plato p WHERE p.nombre LIKE %:nombre% AND p.estado = 'ACTIVO'")
    List<Plato> findByNombreContaining(@Param("nombre") String nombre);
    
    @Query("SELECT p FROM Plato p WHERE p.estado = :estado")
    List<Plato> findByEstado(@Param("estado") Plato.EstadoPlato estado);
}
