package com.tecsup.exam12.config;

import com.tecsup.exam12.entity.*;
import com.tecsup.exam12.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private RoleRepository roleRepository;
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private MesaRepository mesaRepository;
    
    @Autowired
    private ProductoRepository productoRepository;
    
    @Autowired
    private ClienteRepository clienteRepository;
    
    @Autowired
    private PlatoRepository platoRepository;
    
    @Autowired
    private InsumoRepository insumoRepository;
    
    @Autowired
    private ProveedorRepository proveedorRepository;
    
    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        // Crear roles si no existen
        createRolesIfNotExist();
        
        // Crear usuarios por defecto si no existen
        createDefaultUsersIfNotExist();
        
        // Crear mesas por defecto si no existen
        createDefaultTablesIfNotExist();
        
        // Crear productos por defecto si no existen
        createDefaultProductsIfNotExist();
        
        // Crear clientes por defecto si no existen
        createDefaultClientsIfNotExist();
        
        // Crear platos por defecto si no existen
        createDefaultPlatosIfNotExist();
        
        // Crear insumos por defecto si no existen
        createDefaultInsumosIfNotExist();
        
        // Crear proveedores por defecto si no existen
        createDefaultProveedoresIfNotExist();
    }

    private void createRolesIfNotExist() {
        String[] roleNames = {"ADMIN", "MOZO", "COCINERO", "CAJERO"};
        
        for (String roleName : roleNames) {
            if (!roleRepository.existsByName(roleName)) {
                Role role = new Role(roleName);
                roleRepository.save(role);
                System.out.println("Rol creado: " + roleName);
            }
        }
    }

    private void createDefaultUsersIfNotExist() {
        // Usuario Admin
        if (!userRepository.existsByUsername("admin")) {
            Role adminRole = roleRepository.findByName("ADMIN").orElseThrow();
            User admin = new User("admin", passwordEncoder.encode("admin123"), 
                                "Administrador", "Sistema", adminRole);
            userRepository.save(admin);
            System.out.println("Usuario admin creado");
        }

        // Usuario Mozo
        if (!userRepository.existsByUsername("mozo")) {
            Role mozoRole = roleRepository.findByName("MOZO").orElseThrow();
            User mozo = new User("mozo", passwordEncoder.encode("mozo123"), 
                               "Juan Carlos", "Pérez", mozoRole);
            userRepository.save(mozo);
            System.out.println("Usuario mozo creado");
        }

        // Usuario Cocinero
        if (!userRepository.existsByUsername("cocinero")) {
            Role cocineroRole = roleRepository.findByName("COCINERO").orElseThrow();
            User cocinero = new User("cocinero", passwordEncoder.encode("cocinero123"), 
                                   "María Elena", "García", cocineroRole);
            userRepository.save(cocinero);
            System.out.println("Usuario cocinero creado");
        }

        // Usuario Cajero
        if (!userRepository.existsByUsername("cajero")) {
            Role cajeroRole = roleRepository.findByName("CAJERO").orElseThrow();
            User cajero = new User("cajero", passwordEncoder.encode("cajero123"), 
                                 "Luis Alberto", "Rodríguez", cajeroRole);
            userRepository.save(cajero);
            System.out.println("Usuario cajero creado");
        }
    }

    private void createDefaultTablesIfNotExist() {
        if (mesaRepository.count() == 0) {
            // Crear 10 mesas por defecto
            for (int i = 1; i <= 10; i++) {
                Mesa mesa = new Mesa(i, i <= 4 ? 2 : (i <= 8 ? 4 : 6));
                mesaRepository.save(mesa);
            }
            System.out.println("Mesas por defecto creadas");
        }
    }

    private void createDefaultProductsIfNotExist() {
        if (productoRepository.count() == 0) {
            // Entradas
            productoRepository.save(new Producto("Tequeños", "Deliciosos tequeños de queso", 
                new BigDecimal("12.00"), Producto.CategoriaProducto.ENTRADA, 50));
            
            productoRepository.save(new Producto("Causa Limeña", "Causa rellena de pollo", 
                new BigDecimal("15.00"), Producto.CategoriaProducto.ENTRADA, 30));

            // Platos principales
            productoRepository.save(new Producto("Lomo Saltado", "Lomo saltado tradicional con papas fritas", 
                new BigDecimal("28.00"), Producto.CategoriaProducto.PLATO_PRINCIPAL, 25));
            
            productoRepository.save(new Producto("Ají de Gallina", "Ají de gallina con arroz y papas", 
                new BigDecimal("25.00"), Producto.CategoriaProducto.PLATO_PRINCIPAL, 20));
            
            productoRepository.save(new Producto("Ceviche Mixto", "Ceviche de pescado y mariscos", 
                new BigDecimal("32.00"), Producto.CategoriaProducto.PLATO_PRINCIPAL, 15));

            // Bebidas
            productoRepository.save(new Producto("Inca Kola", "Gaseosa Inca Kola 500ml", 
                new BigDecimal("5.00"), Producto.CategoriaProducto.BEBIDA, 100));
            
            productoRepository.save(new Producto("Chicha Morada", "Chicha morada natural", 
                new BigDecimal("8.00"), Producto.CategoriaProducto.BEBIDA, 50));
            
            productoRepository.save(new Producto("Pisco Sour", "Pisco sour tradicional", 
                new BigDecimal("18.00"), Producto.CategoriaProducto.BEBIDA, 30));

            // Postres
            productoRepository.save(new Producto("Suspiro Limeño", "Suspiro a la limeña tradicional", 
                new BigDecimal("12.00"), Producto.CategoriaProducto.POSTRE, 20));
            
            productoRepository.save(new Producto("Mazamorra Morada", "Mazamorra morada con leche", 
                new BigDecimal("10.00"), Producto.CategoriaProducto.POSTRE, 25));

            System.out.println("Productos por defecto creados");
        }
    }

    private void createDefaultClientsIfNotExist() {
        if (clienteRepository.count() == 0) {
            // Crear algunos clientes de prueba
            clienteRepository.save(new Cliente("12345678", "Juan Carlos", "Pérez López", "987654321", "juan.perez@email.com"));
            clienteRepository.save(new Cliente("87654321", "María Elena", "García Rodríguez", "912345678", "maria.garcia@email.com"));
            clienteRepository.save(new Cliente("11223344", "Luis Alberto", "Martínez Silva", "998877665", "luis.martinez@email.com"));
            clienteRepository.save(new Cliente("44332211", "Ana Sofía", "Torres Vega", "955443322", "ana.torres@email.com"));
            
            System.out.println("Clientes por defecto creados");
        }
    }

    private void createDefaultPlatosIfNotExist() {
        if (platoRepository.count() == 0) {
            // Entradas
            platoRepository.save(new Plato("Tequeños de Queso", Plato.TipoPlato.ENTRADA, 
                new BigDecimal("12.00"), "Deliciosos tequeños rellenos de queso"));
            
            platoRepository.save(new Plato("Causa Limeña", Plato.TipoPlato.ENTRADA, 
                new BigDecimal("15.00"), "Causa de papa amarilla rellena de pollo"));

            // Platos de fondo
            platoRepository.save(new Plato("Lomo Saltado", Plato.TipoPlato.FONDO, 
                new BigDecimal("28.00"), "Lomo saltado tradicional con papas fritas y arroz"));
            
            platoRepository.save(new Plato("Ají de Gallina", Plato.TipoPlato.FONDO, 
                new BigDecimal("25.00"), "Ají de gallina cremoso con arroz y papas"));
            
            platoRepository.save(new Plato("Ceviche Mixto", Plato.TipoPlato.FONDO, 
                new BigDecimal("32.00"), "Ceviche de pescado y mariscos frescos"));

            // Bebidas
            platoRepository.save(new Plato("Chicha Morada", Plato.TipoPlato.BEBIDA, 
                new BigDecimal("8.00"), "Chicha morada natural con especias"));
            
            platoRepository.save(new Plato("Pisco Sour", Plato.TipoPlato.BEBIDA, 
                new BigDecimal("18.00"), "Pisco sour tradicional peruano"));

            // Postres
            platoRepository.save(new Plato("Suspiro Limeño", Plato.TipoPlato.POSTRE, 
                new BigDecimal("12.00"), "Suspiro a la limeña tradicional"));
            
            platoRepository.save(new Plato("Mazamorra Morada", Plato.TipoPlato.POSTRE, 
                new BigDecimal("10.00"), "Mazamorra morada con leche condensada"));

            System.out.println("Platos por defecto creados");
        }
    }

    private void createDefaultInsumosIfNotExist() {
        if (insumoRepository.count() == 0) {
            // Insumos básicos
            insumoRepository.save(new Insumo("Arroz", "kg", 50, 10, new BigDecimal("3.50")));
            insumoRepository.save(new Insumo("Papa", "kg", 30, 5, new BigDecimal("2.80")));
            insumoRepository.save(new Insumo("Carne de Res", "kg", 20, 3, new BigDecimal("18.00")));
            insumoRepository.save(new Insumo("Pollo", "kg", 25, 5, new BigDecimal("12.00")));
            insumoRepository.save(new Insumo("Pescado", "kg", 15, 3, new BigDecimal("15.00")));
            insumoRepository.save(new Insumo("Cebolla", "kg", 20, 3, new BigDecimal("2.50")));
            insumoRepository.save(new Insumo("Tomate", "kg", 15, 3, new BigDecimal("3.00")));
            insumoRepository.save(new Insumo("Ají Amarillo", "kg", 10, 2, new BigDecimal("8.00")));
            insumoRepository.save(new Insumo("Leche", "litro", 20, 5, new BigDecimal("4.50")));
            insumoRepository.save(new Insumo("Aceite", "litro", 10, 2, new BigDecimal("6.00")));
            
            System.out.println("Insumos por defecto creados");
        }
    }

    private void createDefaultProveedoresIfNotExist() {
        if (proveedorRepository.count() == 0) {
            // Crear algunos proveedores de prueba
            proveedorRepository.save(new Proveedor("20123456789", "Distribuidora San Juan SAC", 
                "987123456", "ventas@sanjuan.com", "Av. Los Incas 123, Lima"));
            
            proveedorRepository.save(new Proveedor("20987654321", "Mercado Central EIRL", 
                "912987654", "pedidos@mercadocentral.com", "Jr. Ucayali 456, Lima"));
            
            proveedorRepository.save(new Proveedor("20555666777", "Carnes Premium SAC", 
                "955666777", "info@carnespremium.com", "Av. Argentina 789, Callao"));
            
            proveedorRepository.save(new Proveedor("20111222333", "Pescados del Mar SA", 
                "933222111", "ventas@pescadosdelmar.com", "Puerto del Callao 101"));
            
            System.out.println("Proveedores por defecto creados");
        }
    }
}
