package com.tecsup.exam12.controller;

import com.tecsup.exam12.entity.Producto;
import com.tecsup.exam12.service.ProductoService;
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
@RequestMapping("/inventario")
@PreAuthorize("hasRole('ADMIN')")
public class InventarioController {

    @Autowired
    private ProductoService productoService;

    @GetMapping
    public String listarProductos(Model model) {
        List<Producto> productos = productoService.findAll();
        List<Producto> productosStockBajo = productoService.findProductosConStockBajo(10);
        
        model.addAttribute("productos", productos);
        model.addAttribute("productosStockBajo", productosStockBajo);
        
        return "inventario/lista";
    }

    @GetMapping("/nuevo")
    public String nuevoProducto(Model model) {
        model.addAttribute("producto", new Producto());
        model.addAttribute("categorias", Producto.CategoriaProducto.values());
        return "inventario/nuevo";
    }

    @PostMapping("/guardar")
    public String guardarProducto(@Valid @ModelAttribute Producto producto, 
                                 BindingResult result, 
                                 RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            return "inventario/nuevo";
        }

        try {
            productoService.saveProducto(producto);
            redirectAttributes.addFlashAttribute("mensaje", "Producto creado exitosamente");
            redirectAttributes.addFlashAttribute("tipo", "success");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("mensaje", "Error al crear producto: " + e.getMessage());
            redirectAttributes.addFlashAttribute("tipo", "error");
        }

        return "redirect:/inventario";
    }

    @GetMapping("/{id}/editar")
    public String editarProducto(@PathVariable Long id, Model model) {
        Optional<Producto> producto = productoService.findById(id);
        if (producto.isPresent()) {
            model.addAttribute("producto", producto.get());
            model.addAttribute("categorias", Producto.CategoriaProducto.values());
            return "inventario/editar";
        }
        return "redirect:/inventario";
    }

    @PostMapping("/{id}/actualizar")
    public String actualizarProducto(@PathVariable Long id, 
                                    @Valid @ModelAttribute Producto producto, 
                                    BindingResult result, 
                                    RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            return "inventario/editar";
        }

        try {
            producto.setId(id);
            productoService.updateProducto(producto);
            redirectAttributes.addFlashAttribute("mensaje", "Producto actualizado exitosamente");
            redirectAttributes.addFlashAttribute("tipo", "success");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("mensaje", "Error al actualizar producto: " + e.getMessage());
            redirectAttributes.addFlashAttribute("tipo", "error");
        }

        return "redirect:/inventario";
    }

    @PostMapping("/{id}/actualizar-stock")
    public String actualizarStock(@PathVariable Long id, 
                                 @RequestParam Integer nuevoStock,
                                 RedirectAttributes redirectAttributes) {
        try {
            productoService.actualizarStock(id, nuevoStock);
            redirectAttributes.addFlashAttribute("mensaje", "Stock actualizado exitosamente");
            redirectAttributes.addFlashAttribute("tipo", "success");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("mensaje", "Error al actualizar stock: " + e.getMessage());
            redirectAttributes.addFlashAttribute("tipo", "error");
        }
        
        return "redirect:/inventario";
    }

    @PostMapping("/{id}/eliminar")
    public String eliminarProducto(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            productoService.deleteProducto(id);
            redirectAttributes.addFlashAttribute("mensaje", "Producto eliminado exitosamente");
            redirectAttributes.addFlashAttribute("tipo", "success");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("mensaje", "Error al eliminar producto: " + e.getMessage());
            redirectAttributes.addFlashAttribute("tipo", "error");
        }
        
        return "redirect:/inventario";
    }

    @GetMapping("/stock-bajo")
    public String productosStockBajo(Model model) {
        List<Producto> productos = productoService.findProductosConStockBajo(10);
        model.addAttribute("productos", productos);
        return "inventario/stock-bajo";
    }
}
