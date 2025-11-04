package com.tecsup.exam12.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import jakarta.servlet.http.HttpServletRequest;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Aspect
@Component
public class ExceptionHandlingAspect {

    private static final Logger logger = LoggerFactory.getLogger(ExceptionHandlingAspect.class);

    // Intercepta excepciones en los servicios
    @AfterThrowing(pointcut = "execution(* com.tecsup.exam12.service.*.*(..))", throwing = "exception")
    public void handleServiceException(JoinPoint joinPoint, Throwable exception) {
        String methodName = joinPoint.getSignature().getName();
        String className = joinPoint.getTarget().getClass().getSimpleName();
        String usuario = getCurrentUser();
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME);
        
        logger.error("EXCEPCIÓN EN SERVICIO - Timestamp: {}, Usuario: {}, Clase: {}, Método: {}, Error: {}", 
            timestamp, usuario, className, methodName, exception.getMessage(), exception);
        
        // Log adicional para debugging en desarrollo
        if (logger.isDebugEnabled()) {
            Object[] args = joinPoint.getArgs();
            logger.debug("Argumentos del método: {}", java.util.Arrays.toString(args));
        }
    }

    // Intercepta excepciones en los controladores
    @AfterThrowing(pointcut = "execution(* com.tecsup.exam12.controller.*.*(..))", throwing = "exception")
    public void handleControllerException(JoinPoint joinPoint, Throwable exception) {
        String methodName = joinPoint.getSignature().getName();
        String className = joinPoint.getTarget().getClass().getSimpleName();
        String usuario = getCurrentUser();
        String ipAddress = getClientIpAddress();
        String userAgent = getUserAgent();
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME);
        
        logger.error("EXCEPCIÓN EN CONTROLADOR - Timestamp: {}, Usuario: {}, IP: {}, Clase: {}, Método: {}, Error: {}", 
            timestamp, usuario, ipAddress, className, methodName, exception.getMessage(), exception);
        
        // Log información adicional de la request
        try {
            ServletRequestAttributes attributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
            if (attributes != null) {
                HttpServletRequest request = attributes.getRequest();
                logger.error("Detalles de la request - URL: {}, Método HTTP: {}, User-Agent: {}", 
                    request.getRequestURL(), request.getMethod(), userAgent);
            }
        } catch (Exception e) {
            logger.debug("No se pudo obtener información adicional de la request", e);
        }
    }

    // Intercepta excepciones específicas de base de datos
    @AfterThrowing(pointcut = "execution(* com.tecsup.exam12.repository.*.*(..))", throwing = "exception")
    public void handleRepositoryException(JoinPoint joinPoint, Throwable exception) {
        String methodName = joinPoint.getSignature().getName();
        String className = joinPoint.getTarget().getClass().getSimpleName();
        String usuario = getCurrentUser();
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME);
        
        logger.error("EXCEPCIÓN EN REPOSITORIO - Timestamp: {}, Usuario: {}, Repositorio: {}, Método: {}, Error: {}", 
            timestamp, usuario, className, methodName, exception.getMessage());
        
        // Log específico para errores de base de datos
        if (exception.getCause() != null) {
            logger.error("Causa raíz del error de BD: {}", exception.getCause().getMessage());
        }
    }

    private String getCurrentUser() {
        try {
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            if (authentication != null && authentication.isAuthenticated() && 
                !authentication.getName().equals("anonymousUser")) {
                return authentication.getName();
            }
        } catch (Exception e) {
            logger.debug("Error obteniendo usuario actual", e);
        }
        return "ANONYMOUS";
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
            logger.debug("Error obteniendo IP del cliente", e);
        }
        return "UNKNOWN";
    }

    private String getUserAgent() {
        try {
            ServletRequestAttributes attributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
            if (attributes != null) {
                HttpServletRequest request = attributes.getRequest();
                return request.getHeader("User-Agent");
            }
        } catch (Exception e) {
            logger.debug("Error obteniendo User-Agent", e);
        }
        return "UNKNOWN";
    }
}
