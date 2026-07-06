package com.erasm.service.impl;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.erasm.dto.AuditLogDTO;
import com.erasm.entity.AuditLog;
import com.erasm.repository.AuditLogRepository;
import com.erasm.service.AuditLogService;

@Service
public class AuditLogServiceImpl
        implements AuditLogService {

    @Autowired
    private AuditLogRepository auditLogRepository;

    @Override
    public AuditLog addLog(AuditLogDTO dto) {

        AuditLog log = new AuditLog();

        log.setAction(dto.getAction());
        log.setPerformedBy(dto.getPerformedBy());
        log.setDescription(dto.getDescription());

        // Automatically store current date & time
        log.setActionTime(LocalDateTime.now());

        return auditLogRepository.save(log);

    }

    @Override
    public List<AuditLog> getAllLogs() {

        return auditLogRepository.findAll();

    }
    
    @Override
    public AuditLog getLogById(Long id) {

        return auditLogRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Audit Log Not Found"));

    }
    
    @Override
    public void logAction(String action,
                          String performedBy,
                          String description){

        AuditLog log = new AuditLog();

        log.setAction(action);

        log.setPerformedBy(performedBy);

        log.setDescription(description);

        log.setActionTime(LocalDateTime.now());

        auditLogRepository.save(log);

    }

}