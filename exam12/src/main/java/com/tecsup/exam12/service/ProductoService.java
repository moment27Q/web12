package com.tecsup.exam12.service;

import com.tecsup.exam12.entity.Producto;
import com.tecsup.exam12.repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class ProductoService {

    @Autowired
    private ProductoRepository productoRepository;

    public Producto saveProducto(Producto producto) {
        return productoRepository.save(producto);
    }

    public Producto updateProducto(Producto producto) {
        return productoRepository.save(producto);
    }

    public void deleteProducto(Long id) {
        productoRepository.deleteById(id);
    }

    @Transactional(readOnly = true)
    public Optional<Producto> findById(Long id) {
        return productoRepository.findById(id);
    }

    @Transactional(readOnly = true)
    public List<Producto> findAll() {
        return productoRepository.findAll();
    }

    @Transactional(readOnly = true)
    public List<Producto> findProductosDisponibles() {
        return productoRepository.findProductosDisponibles();
    }

    @Transactional(readOnly = true)
    public List<Producto> findByCategoria(Producto.CategoriaProducto categoria) {
        return productoRepository.findByCategoria(categoria);
    }

    @Transactional(readOnly = true)
    public List<Producto> findByNombreContaining(String nombre) {
        return productoRepository.findByNombreContaining(nombre);
    }

    @Transactional(readOnly = true)
    public List<Producto> findProductosConStockBajo(Integer stockMinimo) {
        return productoRepository.findProductosConStockBajo(stockMinimo);
    }

    @Transactional(readOnly = true)
    public List<Producto> findProductosEnStock() {
        return productoRepository.findProductosEnStock();
    }

    public Producto actualizarStock(Long productoId, Integer nuevaCantidad) {
        Optional<Producto> productoOpt = findById(productoId);
        if (productoOpt.isPresent()) {
            Producto producto = productoOpt.get();
            producto.setStock(nuevaCantidad);
            
            // Marcar como no disponible si no hay stock
            if (nuevaCantidad <= 0) {
                producto.setDisponible(false);
            } else {
                producto.setDisponible(true);
            }
            
            return updateProducto(producto);
        }
        throw new RuntimeException("Producto no encontrado con ID: " + productoId);
    }

    public Producto reducirStock(Long productoId, Integer cantidad) {
        Optional<Producto> productoOpt = findById(productoId);
        if (productoOpt.isPresent()) {
            Producto producto = productoOpt.get();
            int nuevoStock = producto.getStock() - cantidad;
            
            if (nuevoStock < 0) {
                throw new RuntimeException("Stock insuficiente para el producto: " + producto.getNombre());
            }
            
            return actualizarStock(productoId, nuevoStock);
        }
        throw new RuntimeException("Producto no encontrado con ID: " + productoId);
    }
}
