package com.tecsup.exam12.controller;

import com.tecsup.exam12.service.PedidoService;
import com.tecsup.exam12.service.MesaService;
import com.tecsup.exam12.service.VentaService;
import com.tecsup.exam12.service.ClienteService;
import com.tecsup.exam12.service.InsumoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @Autowired
    private PedidoService pedidoService;
    
    @Autowired
    private MesaService mesaService;
    
    @Autowired
    private VentaService ventaService;
    
    @Autowired
    private ClienteService clienteService;
    
    @Autowired
    private InsumoService insumoService;

    @GetMapping("/")
    public String home() {
        return "redirect:/dashboard";
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model, Authentication authentication) {
        // Estadísticas generales para el dashboard
        model.addAttribute("pedidosPendientes", pedidoService.countPedidosPendientes());
        model.addAttribute("mesasOcupadas", mesaService.countMesasOcupadas());
        model.addAttribute("ventasHoy", ventaService.countVentasHoy());
        model.addAttribute("totalVentasHoy", ventaService.getTotalVentasHoy());
        model.addAttribute("totalClientes", clienteService.findAll().size());
        model.addAttribute("insumosStockBajo", insumoService.countInsumosConStockBajo());
        
        // Información del usuario actual
        model.addAttribute("usuario", authentication.getName());
        model.addAttribute("roles", authentication.getAuthorities());
        
        return "dashboard";
    }

    @GetMapping("/error")
    public String error() {
        return "error";
    }
}
