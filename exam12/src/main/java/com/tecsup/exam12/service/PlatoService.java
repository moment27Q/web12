package com.tecsup.exam12.service;

import com.tecsup.exam12.entity.Plato;
import com.tecsup.exam12.repository.PlatoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class PlatoService {

    @Autowired
    private PlatoRepository platoRepository;

    public Plato savePlato(Plato plato) {
        return platoRepository.save(plato);
    }

    public Plato updatePlato(Plato plato) {
        return platoRepository.save(plato);
    }

    public void deletePlato(Long id) {
        platoRepository.deleteById(id);
    }

    @Transactional(readOnly = true)
    public Optional<Plato> findById(Long id) {
        return platoRepository.findById(id);
    }

    @Transactional(readOnly = true)
    public List<Plato> findAll() {
        return platoRepository.findAll();
    }

    @Transactional(readOnly = true)
    public List<Plato> findPlatosActivos() {
        return platoRepository.findPlatosActivos();
    }

    @Transactional(readOnly = true)
    public List<Plato> findByTipo(Plato.TipoPlato tipo) {
        return platoRepository.findByTipo(tipo);
    }

    @Transactional(readOnly = true)
    public List<Plato> findByNombreContaining(String nombre) {
        return platoRepository.findByNombreContaining(nombre);
    }

    @Transactional(readOnly = true)
    public List<Plato> findByEstado(Plato.EstadoPlato estado) {
        return platoRepository.findByEstado(estado);
    }

    public Plato cambiarEstadoPlato(Long platoId, Plato.EstadoPlato nuevoEstado) {
        Optional<Plato> platoOpt = findById(platoId);
        if (platoOpt.isPresent()) {
            Plato plato = platoOpt.get();
            plato.setEstado(nuevoEstado);
            return updatePlato(plato);
        }
        throw new RuntimeException("Plato no encontrado con ID: " + platoId);
    }
}
