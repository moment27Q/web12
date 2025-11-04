package com.tecsup.exam12.controller;

import com.tecsup.exam12.entity.Plato;
import com.tecsup.exam12.service.PlatoService;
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
@RequestMapping("/menu")
@PreAuthorize("hasAnyRole('ADMIN', 'COCINERO')")
public class MenuController {

    @Autowired
    private PlatoService platoService;

    @GetMapping
    public String listarPlatos(Model model) {
        List<Plato> platos = platoService.findAll();
        model.addAttribute("platos", platos);
        
        // Estadísticas por tipo
        long entradas = platos.stream().filter(p -> p.getTipo() == Plato.TipoPlato.ENTRADA).count();
        long fondos = platos.stream().filter(p -> p.getTipo() == Plato.TipoPlato.FONDO).count();
        long postres = platos.stream().filter(p -> p.getTipo() == Plato.TipoPlato.POSTRE).count();
        long bebidas = platos.stream().filter(p -> p.getTipo() == Plato.TipoPlato.BEBIDA).count();
        
        model.addAttribute("entradas", entradas);
        model.addAttribute("fondos", fondos);
        model.addAttribute("postres", postres);
        model.addAttribute("bebidas", bebidas);
        
        return "menu/lista";
    }

    @GetMapping("/nuevo")
    @PreAuthorize("hasRole('ADMIN')")
    public String nuevoPlato(Model model) {
        model.addAttribute("plato", new Plato());
        model.addAttribute("tiposPlato", Plato.TipoPlato.values());
        return "menu/nuevo";
    }

    @PostMapping("/guardar")
    @PreAuthorize("hasRole('ADMIN')")
    public String guardarPlato(@Valid @ModelAttribute Plato plato, 
                              BindingResult result, 
                              RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            return "menu/nuevo";
        }

        try {
            platoService.savePlato(plato);
            redirectAttributes.addFlashAttribute("mensaje", "Plato registrado exitosamente");
            redirectAttributes.addFlashAttribute("tipo", "success");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("mensaje", "Error al registrar plato: " + e.getMessage());
            redirectAttributes.addFlashAttribute("tipo", "error");
        }

        return "redirect:/menu";
    }

    @GetMapping("/{id}")
    public String verPlato(@PathVariable Long id, Model model) {
        Optional<Plato> plato = platoService.findById(id);
        if (plato.isPresent()) {
            model.addAttribute("plato", plato.get());
            return "menu/detalle";
        }
        return "redirect:/menu";
    }

    @GetMapping("/{id}/editar")
    @PreAuthorize("hasRole('ADMIN')")
    public String editarPlato(@PathVariable Long id, Model model) {
        Optional<Plato> plato = platoService.findById(id);
        if (plato.isPresent()) {
            model.addAttribute("plato", plato.get());
            model.addAttribute("tiposPlato", Plato.TipoPlato.values());
            return "menu/editar";
        }
        return "redirect:/menu";
    }

    @PostMapping("/{id}/actualizar")
    @PreAuthorize("hasRole('ADMIN')")
    public String actualizarPlato(@PathVariable Long id, 
                                 @Valid @ModelAttribute Plato plato, 
                                 BindingResult result, 
                                 RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            return "menu/editar";
        }

        try {
            plato.setIdPlato(id);
            platoService.updatePlato(plato);
            redirectAttributes.addFlashAttribute("mensaje", "Plato actualizado exitosamente");
            redirectAttributes.addFlashAttribute("tipo", "success");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("mensaje", "Error al actualizar plato: " + e.getMessage());
            redirectAttributes.addFlashAttribute("tipo", "error");
        }

        return "redirect:/menu";
    }

    @PostMapping("/{id}/cambiar-estado")
    @PreAuthorize("hasRole('ADMIN')")
    public String cambiarEstadoPlato(@PathVariable Long id, 
                                    @RequestParam Plato.EstadoPlato estado,
                                    RedirectAttributes redirectAttributes) {
        try {
            platoService.cambiarEstadoPlato(id, estado);
            redirectAttributes.addFlashAttribute("mensaje", "Estado del plato actualizado");
            redirectAttributes.addFlashAttribute("tipo", "success");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("mensaje", "Error al cambiar estado: " + e.getMessage());
            redirectAttributes.addFlashAttribute("tipo", "error");
        }
        
        return "redirect:/menu";
    }

    @GetMapping("/tipo/{tipo}")
    public String platosPorTipo(@PathVariable Plato.TipoPlato tipo, Model model) {
        List<Plato> platos = platoService.findByTipo(tipo);
        model.addAttribute("platos", platos);
        model.addAttribute("tipoSeleccionado", tipo);
        return "menu/por-tipo";
    }

    @GetMapping("/carta")
    @PreAuthorize("hasAnyRole('MOZO', 'ADMIN', 'COCINERO')")
    public String verCarta(Model model) {
        List<Plato> platosActivos = platoService.findPlatosActivos();
        
        // Agrupar por tipo
        List<Plato> entradas = platosActivos.stream()
            .filter(p -> p.getTipo() == Plato.TipoPlato.ENTRADA)
            .toList();
        List<Plato> fondos = platosActivos.stream()
            .filter(p -> p.getTipo() == Plato.TipoPlato.FONDO)
            .toList();
        List<Plato> postres = platosActivos.stream()
            .filter(p -> p.getTipo() == Plato.TipoPlato.POSTRE)
            .toList();
        List<Plato> bebidas = platosActivos.stream()
            .filter(p -> p.getTipo() == Plato.TipoPlato.BEBIDA)
            .toList();
        
        model.addAttribute("entradas", entradas);
        model.addAttribute("fondos", fondos);
        model.addAttribute("postres", postres);
        model.addAttribute("bebidas", bebidas);
        
        return "menu/carta";
    }
}
