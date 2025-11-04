package com.tecsup.exam12.controller;

import com.tecsup.exam12.entity.Venta;
import com.tecsup.exam12.entity.Pedido;
import com.tecsup.exam12.entity.User;
import com.tecsup.exam12.service.VentaService;
import com.tecsup.exam12.service.PedidoService;
import com.tecsup.exam12.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import jakarta.validation.Valid;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/ventas")
@PreAuthorize("hasAnyRole('CAJERO', 'ADMIN')")
public class VentaController {

    @Autowired
    private VentaService ventaService;
    
    @Autowired
    private PedidoService pedidoService;
    
    @Autowired
    private UserService userService;

    @GetMapping
    public String listarVentas(Model model) {
        List<Venta> ventas = ventaService.findAll();
        model.addAttribute("ventas", ventas);
        model.addAttribute("totalVentasHoy", ventaService.getTotalVentasHoy());
        return "ventas/lista";
    }

    @GetMapping("/nueva")
    public String nuevaVenta(Model model) {
        // Obtener pedidos listos para facturar
        List<Pedido> pedidosListos = pedidoService.findByEstado(Pedido.EstadoPedido.LISTO);
        
        model.addAttribute("venta", new Venta());
        model.addAttribute("pedidosListos", pedidosListos);
        model.addAttribute("metodosPago", Venta.MetodoPago.values());
        
        return "ventas/nueva";
    }

    @PostMapping("/guardar")
    public String guardarVenta(@Valid @ModelAttribute Venta venta, 
                              BindingResult result, 
                              Authentication authentication,
                              RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            return "ventas/nueva";
        }

        try {
            // Asignar el cajero actual
            Optional<User> cajero = userService.findByUsername(authentication.getName());
            if (cajero.isPresent()) {
                venta.setCajero(cajero.get());
            }
            
            // Calcular cambio si es pago en efectivo
            if (venta.getMetodoPago() == Venta.MetodoPago.EFECTIVO && 
                venta.getMontoRecibido() != null) {
                BigDecimal cambio = venta.getMontoRecibido().subtract(venta.getTotal());
                venta.setCambio(cambio);
            }
            
            ventaService.saveVenta(venta);
            redirectAttributes.addFlashAttribute("mensaje", "Venta registrada exitosamente");
            redirectAttributes.addFlashAttribute("tipo", "success");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("mensaje", "Error al registrar venta: " + e.getMessage());
            redirectAttributes.addFlashAttribute("tipo", "error");
        }

        return "redirect:/ventas";
    }

    @GetMapping("/{id}")
    public String verVenta(@PathVariable Long id, Model model) {
        Optional<Venta> venta = ventaService.findById(id);
        if (venta.isPresent()) {
            model.addAttribute("venta", venta.get());
            return "ventas/detalle";
        }
        return "redirect:/ventas";
    }

    @GetMapping("/reporte")
    public String reporteVentas(Model model,
                               @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime fechaInicio,
                               @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime fechaFin) {
        
        List<Venta> ventas;
        BigDecimal totalVentas = BigDecimal.ZERO;
        
        if (fechaInicio != null && fechaFin != null) {
            ventas = ventaService.findByFechaVentaBetween(fechaInicio, fechaFin);
            totalVentas = ventaService.getTotalVentasPorPeriodo(fechaInicio, fechaFin);
        } else {
            // Por defecto, mostrar ventas de hoy
            ventas = ventaService.findVentasDeHoy();
            totalVentas = ventaService.getTotalVentasHoy();
        }
        
        model.addAttribute("ventas", ventas);
        model.addAttribute("totalVentas", totalVentas);
        model.addAttribute("fechaInicio", fechaInicio);
        model.addAttribute("fechaFin", fechaFin);
        
        return "ventas/reporte";
    }

    @GetMapping("/factura/{id}")
    public String imprimirFactura(@PathVariable Long id, Model model) {
        Optional<Venta> venta = ventaService.findById(id);
        if (venta.isPresent()) {
            model.addAttribute("venta", venta.get());
            return "ventas/factura";
        }
        return "redirect:/ventas";
    }

    @PostMapping("/{id}/eliminar")
    @PreAuthorize("hasRole('ADMIN')")
    public String eliminarVenta(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            ventaService.deleteVenta(id);
            redirectAttributes.addFlashAttribute("mensaje", "Venta eliminada exitosamente");
            redirectAttributes.addFlashAttribute("tipo", "success");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("mensaje", "Error al eliminar venta: " + e.getMessage());
            redirectAttributes.addFlashAttribute("tipo", "error");
        }
        
        return "redirect:/ventas";
    }
}
