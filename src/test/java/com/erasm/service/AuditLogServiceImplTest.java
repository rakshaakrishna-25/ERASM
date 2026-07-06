package com.erasm.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import java.util.Arrays;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.erasm.dto.AuditLogDTO;
import com.erasm.entity.AuditLog;
import com.erasm.repository.AuditLogRepository;
import com.erasm.service.impl.AuditLogServiceImpl;

@ExtendWith(MockitoExtension.class)
class AuditLogServiceImplTest {

    @Mock
    private AuditLogRepository auditLogRepository;

    @InjectMocks
    private AuditLogServiceImpl auditLogService;

    @Test
    void addLog_ShouldSaveAuditLog() {

        AuditLogDTO dto = new AuditLogDTO();

        dto.setAction("CREATE_USER");
        dto.setPerformedBy("Admin");
        dto.setDescription("Created User");

        when(auditLogRepository.save(any(AuditLog.class)))
                .thenAnswer(i -> i.getArgument(0));

        AuditLog log = auditLogService.addLog(dto);

        assertNotNull(log);
        assertEquals("CREATE_USER", log.getAction());

        verify(auditLogRepository).save(any(AuditLog.class));
    }

    @Test
    void getAllLogs_ShouldReturnAllLogs() {

        AuditLog log1 = new AuditLog();
        AuditLog log2 = new AuditLog();

        when(auditLogRepository.findAll())
                .thenReturn(Arrays.asList(log1, log2));

        assertEquals(2, auditLogService.getAllLogs().size());
    }

    @Test
    void getLogById_ShouldReturnLog() {

        AuditLog log = new AuditLog();

        when(auditLogRepository.findById(1L))
                .thenReturn(Optional.of(log));

        assertNotNull(auditLogService.getLogById(1L));
    }

    @Test
    void logAction_ShouldSaveAuditLog() {

        when(auditLogRepository.save(any(AuditLog.class)))
                .thenAnswer(i -> i.getArgument(0));

        auditLogService.logAction(
                "DELETE_PROJECT",
                "Admin",
                "Deleted Project");

        verify(auditLogRepository)
                .save(any(AuditLog.class));
    }

}