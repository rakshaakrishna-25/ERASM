package com.erasm.service.impl;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.erasm.service.AuditLogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.erasm.dto.CertificationDTO;
import com.erasm.entity.Certification;
import com.erasm.entity.EmployeeSkill;
import com.erasm.repository.CertificationRepository;
import com.erasm.repository.EmployeeSkillRepository;
import com.erasm.service.CertificationService;

@Service
public class CertificationServiceImpl implements CertificationService {

    @Autowired
    private CertificationRepository certificationRepository;

    @Autowired
    private EmployeeSkillRepository employeeSkillRepository;
    
    private static final Logger logger =
            LoggerFactory.getLogger(CertificationServiceImpl.class);
    
    @Autowired
    private AuditLogService auditLogService;

    @Override
    public Certification addCertification(CertificationDTO dto) {

        EmployeeSkill employeeSkill = employeeSkillRepository
                .findById(dto.getEmployeeSkillId())
                .orElseThrow(() ->
                        new RuntimeException("Employee Skill Not Found"));

        Certification certification = new Certification();

        certification.setCertificationName(dto.getCertificationName());
        certification.setIssuingOrganization(dto.getIssuingOrganization());
        certification.setIssueDate(dto.getIssueDate());
        certification.setExpiryDate(dto.getExpiryDate());
        certification.setEmployeeSkill(employeeSkill);

        logger.info("Creating Certification : {}", dto.getCertificationName());
        Certification savedCertification =
                certificationRepository.save(certification);

        logger.info("Certification Created Successfully : {}",
                savedCertification.getCertificationName());

        auditLogService.logAction(
                "CREATE_CERTIFICATION",
                "Admin",
                "Created Certification " +
                savedCertification.getCertificationName()
        );

        return savedCertification;

    }

    @Override
    public List<Certification> getEmployeeCertifications(Long employeeSkillId) {

        EmployeeSkill employeeSkill = employeeSkillRepository
                .findById(employeeSkillId)
                .orElseThrow(() ->
                        new RuntimeException("Employee Skill Not Found"));

        return certificationRepository.findByEmployeeSkill(employeeSkill);

    }

    @Override
    public Certification updateCertification(Long id,
                                             CertificationDTO dto) {

        Certification certification = certificationRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Certification Not Found"));

        certification.setCertificationName(dto.getCertificationName());
        certification.setIssuingOrganization(dto.getIssuingOrganization());
        certification.setIssueDate(dto.getIssueDate());
        certification.setExpiryDate(dto.getExpiryDate());

        logger.info("Updating Certification");

        Certification updatedCertification =
                certificationRepository.save(certification);

        logger.info("Certification Updated Successfully");

        auditLogService.logAction(
                "UPDATE_CERTIFICATION",
                "Admin",
                "Updated Certification " +
                updatedCertification.getCertificationName()
        );

        return updatedCertification;
    }

    @Override
    public void deleteCertification(Long id) {

        Certification certification = certificationRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Certification Not Found"));
        
        logger.warn("Deleting Certification");

        certificationRepository.delete(certification);

        logger.info("Certification Deleted Successfully");

        auditLogService.logAction(
                "DELETE_CERTIFICATION",
                "Admin",
                "Deleted Certification " +
                certification.getCertificationName()
        );

        

    }
    
    @Override
    public List<Certification> getAllCertifications() {
    	
    	

        return certificationRepository.findAll();

    }

}