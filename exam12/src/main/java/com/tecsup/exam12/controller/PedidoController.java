package com.tecsup.exam12.controller;

import com.tecsup.exam12.entity.Pedido;
import com.tecsup.exam12.entity.Mesa;
import com.tecsup.exam12.entity.Producto;
import com.tecsup.exam12.entity.User;
import com.tecsup.exam12.service.PedidoService;
import com.tecsup.exam12.service.MesaService;
import com.tecsup.exam12.service.ProductoService;
import com.tecsup.exam12.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import jakarta.validation.Valid;
import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/pedidos")
@PreAuthorize("hasAnyRole('MOZO', 'COCINERO', 'ADMIN')")
public class PedidoController {

    @Autowired
    private PedidoService pedidoService;
    
    @Autowired
    private MesaService mesaService;
    
    @Autowired
    private ProductoService productoService;
    
    @Autowired
    private UserService userService;

    @GetMapping
    public String listarPedidos(Model model, Authentication authentication) {
        List<Pedido> pedidos;
        
        // Los cocineros solo ven pedidos activos, mozos y admin ven todos
        if (authentication.getAuthorities().stream()
                .anyMatch(auth -> auth.getAuthority().equals("ROLE_COCINERO"))) {
            pedidos = pedidoService.findPedidosActivos();
        } else {
            pedidos = pedidoService.findAll();
        }
        
        model.addAttribute("pedidos", pedidos);
        return "pedidos/lista";
    }

    @GetMapping("/nuevo")
    @PreAuthorize("hasAnyRole('MOZO', 'ADMIN')")
    public String nuevoPedido(Model model) {
        model.addAttribute("pedido", new Pedido());
        model.addAttribute("mesas", mesaService.findMesasDisponibles());
        model.addAttribute("productos", productoService.findProductosEnStock());
        return "pedidos/nuevo";
    }

    @PostMapping("/guardar")
    @PreAuthorize("hasAnyRole('MOZO', 'ADMIN')")
    public String guardarPedido(@Valid @ModelAttribute Pedido pedido, 
                               BindingResult result, 
                               Authentication authentication,
                               RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            return "pedidos/nuevo";
        }

        try {
            // Asignar el usuario actual al pedido
            Optional<User> usuario = userService.findByUsername(authentication.getName());
            if (usuario.isPresent()) {
                pedido.setUsuario(usuario.get());
            }
            
            pedidoService.savePedido(pedido);
            redirectAttributes.addFlashAttribute("mensaje", "Pedido creado exitosamente");
            redirectAttributes.addFlashAttribute("tipo", "success");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("mensaje", "Error al crear el pedido: " + e.getMessage());
            redirectAttributes.addFlashAttribute("tipo", "error");
        }

        return "redirect:/pedidos";
    }

    @GetMapping("/{id}")
    public String verPedido(@PathVariable Long id, Model model) {
        Optional<Pedido> pedido = pedidoService.findById(id);
        if (pedido.isPresent()) {
            model.addAttribute("pedido", pedido.get());
            return "pedidos/detalle";
        }
        return "redirect:/pedidos";
    }

    @PostMapping("/{id}/cambiar-estado")
    @PreAuthorize("hasAnyRole('MOZO', 'COCINERO', 'ADMIN')")
    public String cambiarEstado(@PathVariable Long id, 
                               @RequestParam Pedido.EstadoPedido estado,
                               RedirectAttributes redirectAttributes) {
        try {
            pedidoService.cambiarEstadoPedido(id, estado);
            redirectAttributes.addFlashAttribute("mensaje", "Estado del pedido actualizado");
            redirectAttributes.addFlashAttribute("tipo", "success");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("mensaje", "Error al cambiar estado: " + e.getMessage());
            redirectAttributes.addFlashAttribute("tipo", "error");
        }
        
        return "redirect:/pedidos";
    }

    @GetMapping("/cocina")
    @PreAuthorize("hasAnyRole('COCINERO', 'ADMIN')")
    public String vistaCocina(Model model) {
        List<Pedido> pedidosPendientes = pedidoService.findByEstado(Pedido.EstadoPedido.PENDIENTE);
        List<Pedido> pedidosEnPreparacion = pedidoService.findByEstado(Pedido.EstadoPedido.EN_PREPARACION);
        
        model.addAttribute("pedidosPendientes", pedidosPendientes);
        model.addAttribute("pedidosEnPreparacion", pedidosEnPreparacion);
        
        return "pedidos/cocina";
    }

    @PostMapping("/{id}/eliminar")
    @PreAuthorize("hasAnyRole('MOZO', 'ADMIN')")
    public String eliminarPedido(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            pedidoService.deletePedido(id);
            redirectAttributes.addFlashAttribute("mensaje", "Pedido eliminado exitosamente");
            redirectAttributes.addFlashAttribute("tipo", "success");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("mensaje", "Error al eliminar pedido: " + e.getMessage());
            redirectAttributes.addFlashAttribute("tipo", "error");
        }
        
        return "redirect:/pedidos";
    }
}
