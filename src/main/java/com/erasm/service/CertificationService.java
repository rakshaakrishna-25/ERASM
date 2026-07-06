package com.erasm.service;

import java.util.List;

import com.erasm.dto.CertificationDTO;
import com.erasm.entity.Certification;

public interface CertificationService {

    Certification addCertification(CertificationDTO dto);

    List<Certification> getEmployeeCertifications(Long employeeSkillId);

    Certification updateCertification(Long id,
                                      CertificationDTO dto);

    void deleteCertification(Long id);
    List<Certification> getAllCertifications();

}