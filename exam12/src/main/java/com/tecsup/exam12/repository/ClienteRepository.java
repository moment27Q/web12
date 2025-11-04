package com.tecsup.exam12.repository;

import com.tecsup.exam12.entity.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ClienteRepository extends JpaRepository<Cliente, Long> {
    
    Optional<Cliente> findByDni(String dni);
    
    boolean existsByDni(String dni);
    
    @Query("SELECT c FROM Cliente c WHERE c.estado = 'ACTIVO'")
    List<Cliente> findClientesActivos();
    
    @Query("SELECT c FROM Cliente c WHERE c.nombres LIKE %:nombre% OR c.apellidos LIKE %:nombre%")
    List<Cliente> findByNombreContaining(@Param("nombre") String nombre);
    
    @Query("SELECT c FROM Cliente c WHERE c.correo = :correo")
    Optional<Cliente> findByCorreo(@Param("correo") String correo);
    
    @Query("SELECT c FROM Cliente c WHERE c.telefono = :telefono")
    Optional<Cliente> findByTelefono(@Param("telefono") String telefono);
}
