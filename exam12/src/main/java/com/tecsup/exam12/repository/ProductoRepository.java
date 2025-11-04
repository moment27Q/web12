package com.tecsup.exam12.repository;

import com.tecsup.exam12.entity.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductoRepository extends JpaRepository<Producto, Long> {
    
    @Query("SELECT p FROM Producto p WHERE p.disponible = true")
    List<Producto> findProductosDisponibles();
    
    @Query("SELECT p FROM Producto p WHERE p.categoria = :categoria AND p.disponible = true")
    List<Producto> findByCategoria(@Param("categoria") Producto.CategoriaProducto categoria);
    
    @Query("SELECT p FROM Producto p WHERE p.nombre LIKE %:nombre% AND p.disponible = true")
    List<Producto> findByNombreContaining(@Param("nombre") String nombre);
    
    @Query("SELECT p FROM Producto p WHERE p.stock <= :stockMinimo")
    List<Producto> findProductosConStockBajo(@Param("stockMinimo") Integer stockMinimo);
    
    @Query("SELECT p FROM Producto p WHERE p.stock > 0 AND p.disponible = true")
    List<Producto> findProductosEnStock();
}
