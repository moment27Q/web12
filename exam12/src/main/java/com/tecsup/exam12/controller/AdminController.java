package com.tecsup.exam12.controller;

import com.tecsup.exam12.entity.User;
import com.tecsup.exam12.entity.Role;
import com.tecsup.exam12.entity.Mesa;
import com.tecsup.exam12.entity.Producto;
import com.tecsup.exam12.entity.AuditLog;
import com.tecsup.exam12.service.UserService;
import com.tecsup.exam12.service.MesaService;
import com.tecsup.exam12.service.ProductoService;
import com.tecsup.exam12.service.AuditLogService;
import com.tecsup.exam12.repository.RoleRepository;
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
@RequestMapping("/admin")
@PreAuthorize("hasRole('ADMIN')")
public class AdminController {

    @Autowired
    private UserService userService;
    
    @Autowired
    private MesaService mesaService;
    
    @Autowired
    private ProductoService productoService;
    
    @Autowired
    private AuditLogService auditLogService;
    
    @Autowired
    private RoleRepository roleRepository;

    @GetMapping
    public String adminDashboard(Model model) {
        model.addAttribute("totalUsuarios", userService.findAll().size());
        model.addAttribute("totalMesas", mesaService.findAll().size());
        model.addAttribute("totalProductos", productoService.findAll().size());
        model.addAttribute("auditLogs", auditLogService.findAll().stream().limit(10).toList());
        return "admin/dashboard";
    }

    // Gestión de Usuarios
    @GetMapping("/usuarios")
    public String listarUsuarios(Model model) {
        model.addAttribute("usuarios", userService.findAll());
        return "admin/usuarios/lista";
    }

    @GetMapping("/usuarios/nuevo")
    public String nuevoUsuario(Model model) {
        model.addAttribute("usuario", new User());
        model.addAttribute("roles", roleRepository.findAll());
        return "admin/usuarios/nuevo";
    }

    @PostMapping("/usuarios/guardar")
    public String guardarUsuario(@Valid @ModelAttribute User usuario, 
                                BindingResult result, 
                                RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            return "admin/usuarios/nuevo";
        }

        if (userService.existsByUsername(usuario.getUsername())) {
            redirectAttributes.addFlashAttribute("mensaje", "El nombre de usuario ya existe");
            redirectAttributes.addFlashAttribute("tipo", "error");
            return "redirect:/admin/usuarios/nuevo";
        }

        try {
            userService.saveUser(usuario);
            redirectAttributes.addFlashAttribute("mensaje", "Usuario creado exitosamente");
            redirectAttributes.addFlashAttribute("tipo", "success");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("mensaje", "Error al crear usuario: " + e.getMessage());
            redirectAttributes.addFlashAttribute("tipo", "error");
        }

        return "redirect:/admin/usuarios";
    }

    @GetMapping("/usuarios/{id}/editar")
    public String editarUsuario(@PathVariable Long id, Model model) {
        Optional<User> usuario = userService.findById(id);
        if (usuario.isPresent()) {
            model.addAttribute("usuario", usuario.get());
            model.addAttribute("roles", roleRepository.findAll());
            return "admin/usuarios/editar";
        }
        return "redirect:/admin/usuarios";
    }

    @PostMapping("/usuarios/{id}/actualizar")
    public String actualizarUsuario(@PathVariable Long id, 
                                   @Valid @ModelAttribute User usuario, 
                                   BindingResult result, 
                                   RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            return "admin/usuarios/editar";
        }

        try {
            usuario.setId(id);
            userService.updateUser(usuario);
            redirectAttributes.addFlashAttribute("mensaje", "Usuario actualizado exitosamente");
            redirectAttributes.addFlashAttribute("tipo", "success");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("mensaje", "Error al actualizar usuario: " + e.getMessage());
            redirectAttributes.addFlashAttribute("tipo", "error");
        }

        return "redirect:/admin/usuarios";
    }

    @PostMapping("/usuarios/{id}/eliminar")
    public String eliminarUsuario(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            userService.deleteUser(id);
            redirectAttributes.addFlashAttribute("mensaje", "Usuario eliminado exitosamente");
            redirectAttributes.addFlashAttribute("tipo", "success");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("mensaje", "Error al eliminar usuario: " + e.getMessage());
            redirectAttributes.addFlashAttribute("tipo", "error");
        }
        
        return "redirect:/admin/usuarios";
    }

    // Gestión de Mesas
    @GetMapping("/mesas")
    public String listarMesas(Model model) {
        model.addAttribute("mesas", mesaService.findAll());
        return "admin/mesas/lista";
    }

    @GetMapping("/mesas/nueva")
    public String nuevaMesa(Model model) {
        model.addAttribute("mesa", new Mesa());
        return "admin/mesas/nueva";
    }

    @PostMapping("/mesas/guardar")
    public String guardarMesa(@Valid @ModelAttribute Mesa mesa, 
                             BindingResult result, 
                             RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            return "admin/mesas/nueva";
        }

        if (mesaService.existsByNumero(mesa.getNumero())) {
            redirectAttributes.addFlashAttribute("mensaje", "Ya existe una mesa con ese número");
            redirectAttributes.addFlashAttribute("tipo", "error");
            return "redirect:/admin/mesas/nueva";
        }

        try {
            mesaService.saveMesa(mesa);
            redirectAttributes.addFlashAttribute("mensaje", "Mesa creada exitosamente");
            redirectAttributes.addFlashAttribute("tipo", "success");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("mensaje", "Error al crear mesa: " + e.getMessage());
            redirectAttributes.addFlashAttribute("tipo", "error");
        }

        return "redirect:/admin/mesas";
    }

    // Auditoría
    @GetMapping("/auditoria")
    public String verAuditoria(Model model) {
        model.addAttribute("auditLogs", auditLogService.findAll());
        return "admin/auditoria";
    }
}
