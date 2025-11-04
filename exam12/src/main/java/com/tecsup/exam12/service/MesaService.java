package com.tecsup.exam12.service;

import com.tecsup.exam12.entity.Mesa;
import com.tecsup.exam12.repository.MesaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class MesaService {

    @Autowired
    private MesaRepository mesaRepository;

    public Mesa saveMesa(Mesa mesa) {
        return mesaRepository.save(mesa);
    }

    public Mesa updateMesa(Mesa mesa) {
        return mesaRepository.save(mesa);
    }

    public void deleteMesa(Long id) {
        mesaRepository.deleteById(id);
    }

    @Transactional(readOnly = true)
    public Optional<Mesa> findById(Long id) {
        return mesaRepository.findById(id);
    }

    @Transactional(readOnly = true)
    public List<Mesa> findAll() {
        return mesaRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Optional<Mesa> findByNumero(Integer numero) {
        return mesaRepository.findByNumero(numero);
    }

    @Transactional(readOnly = true)
    public boolean existsByNumero(Integer numero) {
        return mesaRepository.existsByNumero(numero);
    }

    @Transactional(readOnly = true)
    public List<Mesa> findByEstado(Mesa.EstadoMesa estado) {
        return mesaRepository.findByEstado(estado);
    }

    @Transactional(readOnly = true)
    public List<Mesa> findMesasDisponibles() {
        return mesaRepository.findByEstado(Mesa.EstadoMesa.DISPONIBLE);
    }

    @Transactional(readOnly = true)
    public List<Mesa> findMesasDisponiblesPorCapacidad(Integer capacidad) {
        return mesaRepository.findMesasDisponiblesPorCapacidad(capacidad);
    }

    @Transactional(readOnly = true)
    public Long countMesasOcupadas() {
        return mesaRepository.countMesasOcupadas();
    }

    public Mesa cambiarEstadoMesa(Long mesaId, Mesa.EstadoMesa nuevoEstado) {
        Optional<Mesa> mesaOpt = findById(mesaId);
        if (mesaOpt.isPresent()) {
            Mesa mesa = mesaOpt.get();
            mesa.setEstado(nuevoEstado);
            return updateMesa(mesa);
        }
        throw new RuntimeException("Mesa no encontrada con ID: " + mesaId);
    }
}
