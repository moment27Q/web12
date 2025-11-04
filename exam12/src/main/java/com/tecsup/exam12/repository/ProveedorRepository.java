package com.tecsup.exam12.repository;

import com.tecsup.exam12.entity.Proveedor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProveedorRepository extends JpaRepository<Proveedor, Long> {
    
    Optional<Proveedor> findByRuc(String ruc);
    
    boolean existsByRuc(String ruc);
    
    @Query("SELECT p FROM Proveedor p WHERE p.estado = 'ACTIVO'")
    List<Proveedor> findProveedoresActivos();
    
    @Query("SELECT p FROM Proveedor p WHERE p.nombre LIKE %:nombre% AND p.estado = 'ACTIVO'")
    List<Proveedor> findByNombreContaining(@Param("nombre") String nombre);
    
    @Query("SELECT p FROM Proveedor p WHERE p.correo = :correo")
    Optional<Proveedor> findByCorreo(@Param("correo") String correo);
}
