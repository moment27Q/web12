package com.tecsup.exam12.aspect;

import com.tecsup.exam12.entity.AuditLog;
import com.tecsup.exam12.service.AuditLogService;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import jakarta.servlet.http.HttpServletRequest;

@Aspect
@Component
public class AuditAspect {

    private static final Logger logger = LoggerFactory.getLogger(AuditAspect.class);

    @Autowired
    private AuditLogService auditLogService;

    // Intercepta métodos de creación
    @AfterReturning(pointcut = "execution(* com.tecsup.exam12.service.*.save*(..))", returning = "result")
    public void auditCreate(JoinPoint joinPoint, Object result) {
        try {
            String methodName = joinPoint.getSignature().getName();
            String className = joinPoint.getTarget().getClass().getSimpleName();
            String usuario = getCurrentUser();
            String ipAddress = getClientIpAddress();
            
            // Extraer información de la entidad creada
            String entidad = extractEntityName(className);
            Long entidadId = extractEntityId(result);
            
            String detalles = String.format("Método: %s.%s - Entidad creada con ID: %s", 
                className, methodName, entidadId);
            
            AuditLog auditLog = new AuditLog("CREATE", entidad, entidadId, usuario, detalles);
            auditLog.setIpAddress(ipAddress);
            
            auditLogService.save(auditLog);
            
            logger.info("Auditoría CREATE - Usuario: {}, Entidad: {}, ID: {}", usuario, entidad, entidadId);
            
        } catch (Exception e) {
            logger.error("Error en auditoría CREATE: ", e);
        }
    }

    // Intercepta métodos de actualización
    @AfterReturning(pointcut = "execution(* com.tecsup.exam12.service.*.update*(..))", returning = "result")
    public void auditUpdate(JoinPoint joinPoint, Object result) {
        try {
            String methodName = joinPoint.getSignature().getName();
            String className = joinPoint.getTarget().getClass().getSimpleName();
            String usuario = getCurrentUser();
            String ipAddress = getClientIpAddress();
            
            String entidad = extractEntityName(className);
            Long entidadId = extractEntityId(result);
            
            String detalles = String.format("Método: %s.%s - Entidad actualizada con ID: %s", 
                className, methodName, entidadId);
            
            AuditLog auditLog = new AuditLog("UPDATE", entidad, entidadId, usuario, detalles);
            auditLog.setIpAddress(ipAddress);
            
            auditLogService.save(auditLog);
            
            logger.info("Auditoría UPDATE - Usuario: {}, Entidad: {}, ID: {}", usuario, entidad, entidadId);
            
        } catch (Exception e) {
            logger.error("Error en auditoría UPDATE: ", e);
        }
    }

    // Intercepta métodos de eliminación
    @AfterReturning(pointcut = "execution(* com.tecsup.exam12.service.*.delete*(..))")
    public void auditDelete(JoinPoint joinPoint) {
        try {
            String methodName = joinPoint.getSignature().getName();
            String className = joinPoint.getTarget().getClass().getSimpleName();
            String usuario = getCurrentUser();
            String ipAddress = getClientIpAddress();
            
            String entidad = extractEntityName(className);
            Object[] args = joinPoint.getArgs();
            Long entidadId = args.length > 0 ? extractIdFromArgument(args[0]) : null;
            
            String detalles = String.format("Método: %s.%s - Entidad eliminada con ID: %s", 
                className, methodName, entidadId);
            
            AuditLog auditLog = new AuditLog("DELETE", entidad, entidadId, usuario, detalles);
            auditLog.setIpAddress(ipAddress);
            
            auditLogService.save(auditLog);
            
            logger.info("Auditoría DELETE - Usuario: {}, Entidad: {}, ID: {}", usuario, entidad, entidadId);
            
        } catch (Exception e) {
            logger.error("Error en auditoría DELETE: ", e);
        }
    }

    private String getCurrentUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication != null && authentication.isAuthenticated() && 
            !authentication.getName().equals("anonymousUser")) {
            return authentication.getName();
        }
        return "SYSTEM";
    }

    private String getClientIpAddress() {
        try {
            ServletRequestAttributes attributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
            if (attributes != null) {
                HttpServletRequest request = attributes.getRequest();
                String xForwardedFor = request.getHeader("X-Forwarded-For");
                if (xForwardedFor != null && !xForwardedFor.isEmpty()) {
                    return xForwardedFor.split(",")[0].trim();
                }
                return request.getRemoteAddr();
            }
        } catch (Exception e) {
            logger.debug("No se pudo obtener la IP del cliente: ", e);
        }
        return "UNKNOWN";
    }

    private String extractEntityName(String serviceName) {
        // Convierte "PedidoService" a "Pedido"
        if (serviceName.endsWith("Service")) {
            return serviceName.substring(0, serviceName.length() - 7);
        }
        return serviceName;
    }

    private Long extractEntityId(Object entity) {
        if (entity == null) return null;
        
        try {
            // Usar reflexión para obtener el ID
            java.lang.reflect.Method getIdMethod = entity.getClass().getMethod("getId");
            Object id = getIdMethod.invoke(entity);
            return id instanceof Long ? (Long) id : null;
        } catch (Exception e) {
            logger.debug("No se pudo extraer el ID de la entidad: ", e);
            return null;
        }
    }

    private Long extractIdFromArgument(Object arg) {
        if (arg instanceof Long) {
            return (Long) arg;
        } else if (arg instanceof Integer) {
            return ((Integer) arg).longValue();
        }
        return null;
    }
}
