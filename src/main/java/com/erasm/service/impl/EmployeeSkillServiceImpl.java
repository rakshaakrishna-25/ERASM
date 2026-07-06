package com.erasm.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.erasm.dto.EmployeeSkillDTO;
import com.erasm.entity.Employee;
import com.erasm.entity.EmployeeSkill;
import com.erasm.entity.Skill;
import com.erasm.repository.EmployeeRepository;
import com.erasm.repository.EmployeeSkillRepository;
import com.erasm.repository.SkillRepository;
import com.erasm.service.EmployeeSkillService;

@Service
public class EmployeeSkillServiceImpl
        implements EmployeeSkillService {

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private SkillRepository skillRepository;

    @Autowired
    private EmployeeSkillRepository employeeSkillRepository;

    @Override
    public EmployeeSkill assignSkill(EmployeeSkillDTO dto) {

        Employee employee = employeeRepository.findById(dto.getEmployeeId())
                .orElseThrow(() -> new RuntimeException("Employee Not Found"));

        Skill skill = skillRepository.findById(dto.getSkillId())
                .orElseThrow(() -> new RuntimeException("Skill Not Found"));

        EmployeeSkill employeeSkill = new EmployeeSkill();

        employeeSkill.setEmployee(employee);
        employeeSkill.setSkill(skill);
        employeeSkill.setProficiency(dto.getProficiency());
        employeeSkill.setYearsOfExperience(dto.getYearsOfExperience());
        employeeSkill.setCertified(dto.getCertified());

        return employeeSkillRepository.save(employeeSkill);

    }

    @Override
    public List<EmployeeSkill> getEmployeeSkills(Long employeeId) {

        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() -> new RuntimeException("Employee Not Found"));

        return employeeSkillRepository.findByEmployee(employee);

    }

    @Override
    public EmployeeSkill updateEmployeeSkill(Long id,
                                             EmployeeSkillDTO dto) {

        EmployeeSkill employeeSkill =
                employeeSkillRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Employee Skill Not Found"));

        employeeSkill.setProficiency(dto.getProficiency());
        employeeSkill.setYearsOfExperience(dto.getYearsOfExperience());
        employeeSkill.setCertified(dto.getCertified());

        return employeeSkillRepository.save(employeeSkill);

    }

    @Override
    public void deleteEmployeeSkill(Long id) {

        EmployeeSkill employeeSkill =
                employeeSkillRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Employee Skill Not Found"));

        employeeSkillRepository.delete(employeeSkill);

    }

}