package com.tecsup.exam12.controller;

import com.tecsup.exam12.entity.Cliente;
import com.tecsup.exam12.service.ClienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import jakarta.validation.Valid;
import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/clientes")
@PreAuthorize("hasAnyRole('MOZO', 'ADMIN')")
public class ClienteController {

    @Autowired
    private ClienteService clienteService;

    @GetMapping
    public String listarClientes(Model model) {
        List<Cliente> clientes = clienteService.findAll();
        model.addAttribute("clientes", clientes);
        return "clientes/lista";
    }

    @GetMapping("/nuevo")
    public String nuevoCliente(Model model) {
        model.addAttribute("cliente", new Cliente());
        return "clientes/nuevo";
    }

    @PostMapping("/guardar")
    public String guardarCliente(@Valid @ModelAttribute Cliente cliente, 
                                BindingResult result, 
                                RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            return "clientes/nuevo";
        }

        if (clienteService.existsByDni(cliente.getDni())) {
            redirectAttributes.addFlashAttribute("mensaje", "Ya existe un cliente con ese DNI");
            redirectAttributes.addFlashAttribute("tipo", "error");
            return "redirect:/clientes/nuevo";
        }

        try {
            clienteService.saveCliente(cliente);
            redirectAttributes.addFlashAttribute("mensaje", "Cliente registrado exitosamente");
            redirectAttributes.addFlashAttribute("tipo", "success");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("mensaje", "Error al registrar cliente: " + e.getMessage());
            redirectAttributes.addFlashAttribute("tipo", "error");
        }

        return "redirect:/clientes";
    }

    @GetMapping("/{id}")
    public String verCliente(@PathVariable Long id, Model model) {
        Optional<Cliente> cliente = clienteService.findById(id);
        if (cliente.isPresent()) {
            model.addAttribute("cliente", cliente.get());
            return "clientes/detalle";
        }
        return "redirect:/clientes";
    }

    @GetMapping("/{id}/editar")
    public String editarCliente(@PathVariable Long id, Model model) {
        Optional<Cliente> cliente = clienteService.findById(id);
        if (cliente.isPresent()) {
            model.addAttribute("cliente", cliente.get());
            return "clientes/editar";
        }
        return "redirect:/clientes";
    }

    @PostMapping("/{id}/actualizar")
    public String actualizarCliente(@PathVariable Long id, 
                                   @Valid @ModelAttribute Cliente cliente, 
                                   BindingResult result, 
                                   RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            return "clientes/editar";
        }

        try {
            cliente.setIdCliente(id);
            clienteService.updateCliente(cliente);
            redirectAttributes.addFlashAttribute("mensaje", "Cliente actualizado exitosamente");
            redirectAttributes.addFlashAttribute("tipo", "success");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("mensaje", "Error al actualizar cliente: " + e.getMessage());
            redirectAttributes.addFlashAttribute("tipo", "error");
        }

        return "redirect:/clientes";
    }

    @PostMapping("/{id}/cambiar-estado")
    public String cambiarEstadoCliente(@PathVariable Long id, 
                                      @RequestParam Cliente.EstadoCliente estado,
                                      RedirectAttributes redirectAttributes) {
        try {
            clienteService.cambiarEstadoCliente(id, estado);
            redirectAttributes.addFlashAttribute("mensaje", "Estado del cliente actualizado");
            redirectAttributes.addFlashAttribute("tipo", "success");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("mensaje", "Error al cambiar estado: " + e.getMessage());
            redirectAttributes.addFlashAttribute("tipo", "error");
        }
        
        return "redirect:/clientes";
    }

    @GetMapping("/buscar")
    public String buscarClientes(@RequestParam(required = false) String nombre,
                                @RequestParam(required = false) String dni,
                                Model model) {
        List<Cliente> clientes;
        
        if (dni != null && !dni.isEmpty()) {
            Optional<Cliente> cliente = clienteService.findByDni(dni);
            clientes = cliente.isPresent() ? List.of(cliente.get()) : List.of();
        } else if (nombre != null && !nombre.isEmpty()) {
            clientes = clienteService.findByNombreContaining(nombre);
        } else {
            clientes = clienteService.findAll();
        }
        
        model.addAttribute("clientes", clientes);
        model.addAttribute("busquedaNombre", nombre);
        model.addAttribute("busquedaDni", dni);
        
        return "clientes/lista";
    }
}
