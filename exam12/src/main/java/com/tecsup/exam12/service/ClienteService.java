package com.tecsup.exam12.service;

import com.tecsup.exam12.entity.Cliente;
import com.tecsup.exam12.repository.ClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class ClienteService {

    @Autowired
    private ClienteRepository clienteRepository;

    public Cliente saveCliente(Cliente cliente) {
        return clienteRepository.save(cliente);
    }

    public Cliente updateCliente(Cliente cliente) {
        return clienteRepository.save(cliente);
    }

    public void deleteCliente(Long id) {
        clienteRepository.deleteById(id);
    }

    @Transactional(readOnly = true)
    public Optional<Cliente> findById(Long id) {
        return clienteRepository.findById(id);
    }

    @Transactional(readOnly = true)
    public List<Cliente> findAll() {
        return clienteRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Optional<Cliente> findByDni(String dni) {
        return clienteRepository.findByDni(dni);
    }

    @Transactional(readOnly = true)
    public boolean existsByDni(String dni) {
        return clienteRepository.existsByDni(dni);
    }

    @Transactional(readOnly = true)
    public List<Cliente> findClientesActivos() {
        return clienteRepository.findClientesActivos();
    }

    @Transactional(readOnly = true)
    public List<Cliente> findByNombreContaining(String nombre) {
        return clienteRepository.findByNombreContaining(nombre);
    }

    @Transactional(readOnly = true)
    public Optional<Cliente> findByCorreo(String correo) {
        return clienteRepository.findByCorreo(correo);
    }

    @Transactional(readOnly = true)
    public Optional<Cliente> findByTelefono(String telefono) {
        return clienteRepository.findByTelefono(telefono);
    }

    public Cliente cambiarEstadoCliente(Long clienteId, Cliente.EstadoCliente nuevoEstado) {
        Optional<Cliente> clienteOpt = findById(clienteId);
        if (clienteOpt.isPresent()) {
            Cliente cliente = clienteOpt.get();
            cliente.setEstado(nuevoEstado);
            return updateCliente(cliente);
        }
        throw new RuntimeException("Cliente no encontrado con ID: " + clienteId);
    }
}
