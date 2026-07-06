package com.erasm.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import java.time.LocalDate;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.erasm.dto.CertificationDTO;
import com.erasm.entity.Certification;
import com.erasm.entity.EmployeeSkill;
import com.erasm.repository.CertificationRepository;
import com.erasm.repository.EmployeeSkillRepository;
import com.erasm.service.impl.CertificationServiceImpl;

@ExtendWith(MockitoExtension.class)
class CertificationServiceImplTest {

    @Mock
    private CertificationRepository certificationRepository;

    @Mock
    private EmployeeSkillRepository employeeSkillRepository;

    @Mock
    private AuditLogService auditLogService;

    @InjectMocks
    private CertificationServiceImpl certificationService;

    @Test
    void addCertification_ShouldSaveCertification() {

        CertificationDTO dto = new CertificationDTO();

        dto.setCertificationName("AWS");
        dto.setIssuingOrganization("Amazon");
        dto.setIssueDate(LocalDate.now());
        dto.setExpiryDate(LocalDate.now().plusYears(2));
        dto.setEmployeeSkillId(1L);

        EmployeeSkill employeeSkill = new EmployeeSkill();
        employeeSkill.setEmployeeSkillId(1L);

        when(employeeSkillRepository.findById(1L))
                .thenReturn(Optional.of(employeeSkill));

        when(certificationRepository.save(any(Certification.class)))
                .thenAnswer(i -> i.getArgument(0));

        Certification certification =
                certificationService.addCertification(dto);

        assertNotNull(certification);

        assertEquals("AWS",
                certification.getCertificationName());

        verify(certificationRepository)
                .save(any(Certification.class));
    }

    @Test
    void updateCertification_ShouldUpdateCertification() {

        Certification certification = new Certification();

        certification.setCertificationId(1L);
        certification.setCertificationName("AWS");

        CertificationDTO dto = new CertificationDTO();

        dto.setCertificationName("Azure");
        dto.setIssuingOrganization("Microsoft");
        dto.setIssueDate(LocalDate.now());
        dto.setExpiryDate(LocalDate.now().plusYears(1));

        when(certificationRepository.findById(1L))
                .thenReturn(Optional.of(certification));

        when(certificationRepository.save(any(Certification.class)))
                .thenAnswer(i -> i.getArgument(0));

        Certification updated =
                certificationService.updateCertification(1L, dto);

        assertEquals("Azure",
                updated.getCertificationName());

        verify(certificationRepository)
                .save(any(Certification.class));
    }

    @Test
    void deleteCertification_ShouldDeleteCertification() {

        Certification certification = new Certification();

        certification.setCertificationId(1L);

        certification.setCertificationName("AWS");

        when(certificationRepository.findById(1L))
                .thenReturn(Optional.of(certification));

        certificationService.deleteCertification(1L);

        verify(certificationRepository)
                .delete(certification);
    }

}