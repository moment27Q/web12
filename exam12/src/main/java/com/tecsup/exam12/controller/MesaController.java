package com.tecsup.exam12.controller;

import com.tecsup.exam12.entity.Mesa;
import com.tecsup.exam12.service.MesaService;
import com.tecsup.exam12.service.PedidoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/mesas")
@PreAuthorize("hasAnyRole('MOZO', 'ADMIN')")
public class MesaController {

    @Autowired
    private MesaService mesaService;
    
    @Autowired
    private PedidoService pedidoService;

    @GetMapping
    public String listarMesas(Model model) {
        List<Mesa> mesas = mesaService.findAll();
        model.addAttribute("mesas", mesas);
        
        // Estadísticas de mesas
        long mesasDisponibles = mesas.stream()
            .filter(m -> m.getEstado() == Mesa.EstadoMesa.DISPONIBLE)
            .count();
        long mesasOcupadas = mesas.stream()
            .filter(m -> m.getEstado() == Mesa.EstadoMesa.OCUPADA)
            .count();
        long mesasReservadas = mesas.stream()
            .filter(m -> m.getEstado() == Mesa.EstadoMesa.RESERVADA)
            .count();
            
        model.addAttribute("mesasDisponibles", mesasDisponibles);
        model.addAttribute("mesasOcupadas", mesasOcupadas);
        model.addAttribute("mesasReservadas", mesasReservadas);
        
        return "mesas/lista";
    }

    @GetMapping("/{id}")
    public String verMesa(@PathVariable Long id, Model model) {
        Optional<Mesa> mesa = mesaService.findById(id);
        if (mesa.isPresent()) {
            model.addAttribute("mesa", mesa.get());
            model.addAttribute("pedidos", pedidoService.findByMesaId(id));
            return "mesas/detalle";
        }
        return "redirect:/mesas";
    }

    @PostMapping("/{id}/cambiar-estado")
    public String cambiarEstado(@PathVariable Long id, 
                               @RequestParam Mesa.EstadoMesa estado,
                               RedirectAttributes redirectAttributes) {
        try {
            mesaService.cambiarEstadoMesa(id, estado);
            redirectAttributes.addFlashAttribute("mensaje", "Estado de la mesa actualizado");
            redirectAttributes.addFlashAttribute("tipo", "success");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("mensaje", "Error al cambiar estado: " + e.getMessage());
            redirectAttributes.addFlashAttribute("tipo", "error");
        }
        
        return "redirect:/mesas";
    }

    @GetMapping("/disponibles")
    public String mesasDisponibles(Model model) {
        List<Mesa> mesas = mesaService.findMesasDisponibles();
        model.addAttribute("mesas", mesas);
        return "mesas/disponibles";
    }

    @GetMapping("/ocupadas")
    public String mesasOcupadas(Model model) {
        List<Mesa> mesas = mesaService.findByEstado(Mesa.EstadoMesa.OCUPADA);
        model.addAttribute("mesas", mesas);
        return "mesas/ocupadas";
    }
}
