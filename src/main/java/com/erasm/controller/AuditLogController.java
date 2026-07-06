package com.erasm.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.erasm.dto.AuditLogDTO;
import com.erasm.entity.AuditLog;
import com.erasm.service.AuditLogService;

@RestController
@RequestMapping("/api/audit-logs")
public class AuditLogController {

    @Autowired
    private AuditLogService auditLogService;

    @PostMapping
    public AuditLog addLog(
            @RequestBody AuditLogDTO dto){

        return auditLogService.addLog(dto);

    }

    @PreAuthorize("hasAuthority('ADMIN')")
    @GetMapping
    public List<AuditLog> getAllLogs(){

        return auditLogService.getAllLogs();

    }
    
    @PreAuthorize("hasAuthority('ADMIN')")
    @GetMapping("/{id}")
    public AuditLog getLogById(@PathVariable Long id){

        return auditLogService.getLogById(id);

    }

}