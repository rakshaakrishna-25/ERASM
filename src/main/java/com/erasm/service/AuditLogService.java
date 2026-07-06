package com.erasm.service;

import java.util.List;

import com.erasm.dto.AuditLogDTO;
import com.erasm.entity.AuditLog;

public interface AuditLogService {

    AuditLog addLog(AuditLogDTO dto);

    List<AuditLog> getAllLogs();
    
    AuditLog getLogById(Long id);
    
    void logAction(String action,
            String performedBy,
            String description);
    
    

}