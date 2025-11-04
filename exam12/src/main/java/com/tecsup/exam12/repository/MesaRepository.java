package com.tecsup.exam12.repository;

import com.tecsup.exam12.entity.Mesa;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface MesaRepository extends JpaRepository<Mesa, Long> {
    
    Optional<Mesa> findByNumero(Integer numero);
    
    boolean existsByNumero(Integer numero);
    
    @Query("SELECT m FROM Mesa m WHERE m.estado = :estado")
    List<Mesa> findByEstado(@Param("estado") Mesa.EstadoMesa estado);
    
    @Query("SELECT m FROM Mesa m WHERE m.capacidad >= :capacidad AND m.estado = 'DISPONIBLE'")
    List<Mesa> findMesasDisponiblesPorCapacidad(@Param("capacidad") Integer capacidad);
    
    @Query("SELECT COUNT(m) FROM Mesa m WHERE m.estado = 'OCUPADA'")
    Long countMesasOcupadas();
}
