package com.erasm.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.erasm.dto.CertificationDTO;
import com.erasm.entity.Certification;
import com.erasm.service.CertificationService;

@RestController
@RequestMapping("/api/certifications")
public class CertificationController {

    @Autowired
    private CertificationService certificationService;

    @PreAuthorize("hasAuthority('ADMIN')")
    @PostMapping
    public Certification addCertification(
            @RequestBody CertificationDTO dto){

        return certificationService.addCertification(dto);

    }

    @GetMapping("/{employeeSkillId}")
    public List<Certification> getEmployeeCertifications(
            @PathVariable Long employeeSkillId){

        return certificationService
                .getEmployeeCertifications(employeeSkillId);

    }

    @PreAuthorize("hasAuthority('ADMIN')")
    @PutMapping("/{id}")
    public Certification updateCertification(
            @PathVariable Long id,
            @RequestBody CertificationDTO dto){

        return certificationService
                .updateCertification(id, dto);

    }
    
    @PreAuthorize("hasAuthority('ADMIN')")
    @DeleteMapping("/{id}")
    public String deleteCertification(
            @PathVariable Long id){

        certificationService.deleteCertification(id);

        return "Certification Deleted Successfully";

    }
    
    @GetMapping
    public List<Certification> getAllCertifications() {

        return certificationService.getAllCertifications();

    }

}