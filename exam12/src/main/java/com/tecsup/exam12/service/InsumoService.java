package com.tecsup.exam12.service;

import com.tecsup.exam12.entity.Insumo;
import com.tecsup.exam12.repository.InsumoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class InsumoService {

    @Autowired
    private InsumoRepository insumoRepository;

    public Insumo saveInsumo(Insumo insumo) {
        return insumoRepository.save(insumo);
    }

    public Insumo updateInsumo(Insumo insumo) {
        return insumoRepository.save(insumo);
    }

    public void deleteInsumo(Long id) {
        insumoRepository.deleteById(id);
    }

    @Transactional(readOnly = true)
    public Optional<Insumo> findById(Long id) {
        return insumoRepository.findById(id);
    }

    @Transactional(readOnly = true)
    public List<Insumo> findAll() {
        return insumoRepository.findAll();
    }

    @Transactional(readOnly = true)
    public List<Insumo> findInsumosActivos() {
        return insumoRepository.findInsumosActivos();
    }

    @Transactional(readOnly = true)
    public List<Insumo> findInsumosConStockBajo() {
        return insumoRepository.findInsumosConStockBajo();
    }

    @Transactional(readOnly = true)
    public List<Insumo> findByNombreContaining(String nombre) {
        return insumoRepository.findByNombreContaining(nombre);
    }

    @Transactional(readOnly = true)
    public List<Insumo> findInsumosEnStock() {
        return insumoRepository.findInsumosEnStock();
    }

    @Transactional(readOnly = true)
    public Long countInsumosConStockBajo() {
        return insumoRepository.countInsumosConStockBajo();
    }

    public Insumo actualizarStock(Long insumoId, Integer nuevoStock) {
        Optional<Insumo> insumoOpt = findById(insumoId);
        if (insumoOpt.isPresent()) {
            Insumo insumo = insumoOpt.get();
            insumo.setStock(nuevoStock);
            return updateInsumo(insumo);
        }
        throw new RuntimeException("Insumo no encontrado con ID: " + insumoId);
    }

    public Insumo reducirStock(Long insumoId, Integer cantidad) {
        Optional<Insumo> insumoOpt = findById(insumoId);
        if (insumoOpt.isPresent()) {
            Insumo insumo = insumoOpt.get();
            insumo.reducirStock(cantidad);
            return updateInsumo(insumo);
        }
        throw new RuntimeException("Insumo no encontrado con ID: " + insumoId);
    }

    public Insumo aumentarStock(Long insumoId, Integer cantidad) {
        Optional<Insumo> insumoOpt = findById(insumoId);
        if (insumoOpt.isPresent()) {
            Insumo insumo = insumoOpt.get();
            insumo.aumentarStock(cantidad);
            return updateInsumo(insumo);
        }
        throw new RuntimeException("Insumo no encontrado con ID: " + insumoId);
    }
}
