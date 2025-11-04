package com.tecsup.exam12.service;

import com.tecsup.exam12.entity.AuditLog;
import com.tecsup.exam12.repository.AuditLogRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@Transactional
public class AuditLogService {

    @Autowired
    private AuditLogRepository auditLogRepository;

    public AuditLog save(AuditLog auditLog) {
        return auditLogRepository.save(auditLog);
    }

    @Transactional(readOnly = true)
    public List<AuditLog> findAll() {
        return auditLogRepository.findAllOrderByFechaDesc();
    }

    @Transactional(readOnly = true)
    public List<AuditLog> findByUsuario(String usuario) {
        return auditLogRepository.findByUsuario(usuario);
    }

    @Transactional(readOnly = true)
    public List<AuditLog> findByEntidad(String entidad) {
        return auditLogRepository.findByEntidad(entidad);
    }

    @Transactional(readOnly = true)
    public List<AuditLog> findByAccion(String accion) {
        return auditLogRepository.findByAccion(accion);
    }

    @Transactional(readOnly = true)
    public List<AuditLog> findByFechaHoraBetween(LocalDateTime fechaInicio, LocalDateTime fechaFin) {
        return auditLogRepository.findByFechaHoraBetween(fechaInicio, fechaFin);
    }
}
