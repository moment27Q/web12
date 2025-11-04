# Sistema de Gestión de Restaurante "Sabor Gourmet"

## Descripción del Proyecto

Sistema empresarial desarrollado con Spring Boot para la gestión integral de un restaurante, implementando conceptos de AOP (Programación Orientada a Aspectos) y Spring Security para el manejo de autenticación y autorización.

## Características Principales

### 🏗️ Arquitectura
- **Framework**: Spring Boot 3.5.7
- **Patrón**: MVC (Model-View-Controller)
- **Frontend**: Thymeleaf + Bootstrap 5
- **Base de Datos**: MySQL con Spring Data JPA
- **Seguridad**: Spring Security con BCrypt

### 🔐 Sistema de Roles y Permisos

#### Roles Implementados:
- **ADMIN**: Acceso completo al sistema
- **MOZO**: Gestión de pedidos y mesas
- **COCINERO**: Vista de cocina y actualización de estados de pedidos
- **CAJERO**: Procesamiento de ventas y reportes

#### Restricciones de Acceso:
- `/admin/**` → Solo ADMIN
- `/pedidos/**` → MOZO, COCINERO y ADMIN
- `/ventas/**` → CAJERO y ADMIN
- `/inventario/**` → Solo ADMIN
- `/mesas/**` → MOZO y ADMIN

### 🧩 Programación Orientada a Aspectos (AOP)

#### Aspectos Implementados:

1. **Aspecto de Auditoría (AuditAspect)**
   - Registra automáticamente todas las operaciones CRUD
   - Captura información del usuario, IP, timestamp
   - Almacena logs en la tabla `audit_logs`
   - Intercepta métodos: `save*`, `update*`, `delete*`

2. **Aspecto de Manejo de Excepciones (ExceptionHandlingAspect)**
   - Captura y registra excepciones en servicios, controladores y repositorios
   - Proporciona información detallada para debugging
   - Incluye contexto de la request HTTP

### 📊 Módulos del Sistema

#### 1. Gestión de Usuarios
- CRUD completo de usuarios
- Asignación de roles
- Encriptación de contraseñas con BCrypt

#### 2. Gestión de Mesas
- Control de estados: DISPONIBLE, OCUPADA, RESERVADA
- Capacidad configurable
- Integración con sistema de pedidos

#### 3. Gestión de Pedidos
- Estados: PENDIENTE, EN_PREPARACION, LISTO, ENTREGADO, CANCELADO
- Vista específica para cocina
- Cálculo automático de totales

#### 4. Gestión de Inventario
- Categorías de productos: ENTRADA, PLATO_PRINCIPAL, POSTRE, BEBIDA, APERITIVO
- Control de stock
- Alertas de stock bajo

#### 5. Sistema de Ventas
- Múltiples métodos de pago: EFECTIVO, TARJETA_CREDITO, TARJETA_DEBITO, TRANSFERENCIA
- Cálculo automático de cambio
- Generación de reportes

#### 6. Sistema de Auditoría
- Registro automático de todas las operaciones
- Trazabilidad completa de acciones
- Filtros por usuario, entidad, acción y fecha

## 🚀 Instalación y Configuración

### Prerrequisitos
- Java 17+
- MySQL 8.0+
- Maven 3.6+

### Pasos de Instalación

1. **Clonar el repositorio**
```bash
git clone <repository-url>
cd exam12
```

2. **Configurar Base de Datos**
```sql
CREATE DATABASE sabor_gourmet;
```

3. **Configurar application.properties**
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/sabor_gourmet
spring.datasource.username=tu_usuario
spring.datasource.password=tu_contraseña
```

4. **Ejecutar la aplicación**
```bash
mvn spring-boot:run
```

5. **Acceder al sistema**
- URL: http://localhost:8080
- La aplicación creará automáticamente los datos iniciales

## 👥 Usuarios por Defecto

| Usuario | Contraseña | Rol | Descripción |
|---------|------------|-----|-------------|
| admin | admin123 | ADMIN | Administrador del sistema |
| mozo | mozo123 | MOZO | Juan Carlos Pérez |
| cocinero | cocinero123 | COCINERO | María Elena García |
| cajero | cajero123 | CAJERO | Luis Alberto Rodríguez |

## 📁 Estructura del Proyecto

```
src/main/java/com/tecsup/exam12/
├── aspect/                 # Aspectos AOP
│   ├── AuditAspect.java
│   └── ExceptionHandlingAspect.java
├── config/                 # Configuraciones
│   ├── SecurityConfig.java
│   └── DataInitializer.java
├── controller/             # Controladores MVC
├── entity/                 # Entidades JPA
├── repository/             # Repositorios Spring Data
├── service/                # Servicios de negocio
└── Exam12Application.java  # Clase principal

src/main/resources/
├── templates/              # Plantillas Thymeleaf
│   ├── layout/
│   ├── pedidos/
│   ├── admin/
│   └── ...
└── application.properties  # Configuración de la aplicación
```

## 🎯 Funcionalidades Destacadas

### Dashboard Inteligente
- Estadísticas en tiempo real
- Paneles específicos por rol
- Accesos rápidos contextuales

### Sistema de Auditoría Automática
- Registro transparente de operaciones
- Sin impacto en el rendimiento
- Información completa de trazabilidad

### Interfaz Responsive
- Diseño moderno con Bootstrap 5
- Adaptable a dispositivos móviles
- Iconografía intuitiva

### Seguridad Robusta
- Autenticación basada en sesiones
- Autorización granular por endpoints
- Protección CSRF integrada

## 🔧 Tecnologías Utilizadas

- **Backend**: Spring Boot, Spring Security, Spring Data JPA, Spring AOP
- **Frontend**: Thymeleaf, Bootstrap 5, Bootstrap Icons
- **Base de Datos**: MySQL, Hibernate
- **Herramientas**: Maven, BCrypt
- **Patrones**: MVC, Repository, AOP, Dependency Injection

## 📈 Aspectos Técnicos Avanzados

### Implementación AOP
- Uso de `@Aspect` y `@Component`
- Pointcuts específicos para operaciones CRUD
- Manejo de excepciones transversal
- Logging automático con contexto completo

### Seguridad Implementada
- Configuración declarativa con `@PreAuthorize`
- Roles jerárquicos y permisos granulares
- Protección de endpoints por patrones de URL
- Gestión de sesiones y logout seguro

### Arquitectura de Servicios
- Transacciones declarativas con `@Transactional`
- Separación clara de responsabilidades
- Inyección de dependencias con Spring
- Manejo de excepciones personalizado

## 🎓 Aspectos Académicos

Este proyecto demuestra la implementación práctica de:
- Programación Orientada a Aspectos (AOP)
- Patrones de diseño empresarial
- Arquitectura MVC robusta
- Seguridad en aplicaciones web
- Persistencia con JPA/Hibernate
- Desarrollo full-stack con Spring Boot

## 📝 Notas del Desarrollador

El sistema ha sido diseñado con un enfoque estudiantil, implementando las mejores prácticas de desarrollo empresarial mientras mantiene la simplicidad necesaria para fines académicos. Cada componente está documentado y estructurado para facilitar el aprendizaje y la comprensión de los conceptos implementados.

---

**Desarrollado por**: Estudiante de Ingeniería de Software  
**Framework**: Spring Boot 3.5.7  
**Fecha**: Noviembre 2024
