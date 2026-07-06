package com.erasm.service.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.erasm.dto.ReportDTO;
import com.erasm.entity.Employee;
import com.erasm.entity.EmployeeSkill;
import com.erasm.entity.Project;
import com.erasm.entity.ResourceRequest;
import com.erasm.entity.Skill;

import com.erasm.repository.EmployeeSkillRepository;
import com.erasm.repository.ProjectRepository;
import com.erasm.repository.ResourceRequestRepository;
import com.erasm.repository.SkillRepository;

import com.erasm.service.ReportService;

@Service
public class ReportServiceImpl implements ReportService {

    @Autowired
    private SkillRepository skillRepository;

    @Autowired
    private EmployeeSkillRepository employeeSkillRepository;
    
    @Autowired
    private ProjectRepository projectRepository;

    @Autowired
    private ResourceRequestRepository requestRepository;
    
    @Override
    public List<Project> getProjectsByStatus(String status){

        return projectRepository.findByStatus(status);

    }
    
    @Override
    public List<ResourceRequest> getPendingRequests(){

        return requestRepository.findByRequestStatus("PENDING");

    }

    @Override
    public List<ReportDTO> getEmployeesBySkill(String skillName) {

        Skill skill = skillRepository.findBySkillName(skillName)
                .orElseThrow(() -> new RuntimeException("Skill Not Found"));

        List<EmployeeSkill> employeeSkills =
                employeeSkillRepository.findBySkill(skill);

        List<ReportDTO> reports = new ArrayList<>();

        for(EmployeeSkill es : employeeSkills){

            Employee employee = es.getEmployee();

            ReportDTO dto = new ReportDTO();

            dto.setEmployeeCode(employee.getEmployeeCode());

            dto.setEmployeeName(
                    employee.getUser().getFirstName()
                    +" "+
                    employee.getUser().getLastName());

            dto.setDepartment(employee.getDepartment());

            dto.setDesignation(employee.getDesignation());

            dto.setSkillName(skill.getSkillName());

            dto.setExperience(
                    es.getYearsOfExperience());

            reports.add(dto);

        }

        return reports;

    }

}