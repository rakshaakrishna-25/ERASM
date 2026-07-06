package com.erasm.service.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.erasm.dto.EmployeeMatchDTO;
import com.erasm.entity.Employee;
import com.erasm.entity.EmployeeSkill;
import com.erasm.entity.ResourceRequest;
import com.erasm.repository.EmployeeSkillRepository;
import com.erasm.repository.ResourceRequestRepository;
import com.erasm.service.MatchingService;

@Service
public class MatchingServiceImpl implements MatchingService {

    @Autowired
    private ResourceRequestRepository requestRepository;

    @Autowired
    private EmployeeSkillRepository employeeSkillRepository;

    @Override
    public List<EmployeeMatchDTO> findMatchingEmployees(Long requestId) {

        ResourceRequest request = requestRepository.findById(requestId)
                .orElseThrow(() -> new RuntimeException("Request Not Found"));

        List<EmployeeSkill> employeeSkills =
                employeeSkillRepository.findBySkill(request.getSkill());

        List<EmployeeMatchDTO> result = new ArrayList<>();

        for(EmployeeSkill es : employeeSkills){

            if(es.getYearsOfExperience() >=
                    request.getMinimumExperience()){

                Employee employee = es.getEmployee();

                EmployeeMatchDTO dto =
                        new EmployeeMatchDTO();

                dto.setEmployeeId(employee.getEmployeeId());
                dto.setEmployeeCode(employee.getEmployeeCode());

                dto.setEmployeeName(
                        employee.getUser().getFirstName()
                        +" "+
                        employee.getUser().getLastName());

                dto.setDepartment(employee.getDepartment());

                dto.setDesignation(employee.getDesignation());

                dto.setSkillName(
                        es.getSkill().getSkillName());

                dto.setYearsOfExperience(
                        es.getYearsOfExperience());

                dto.setProficiency(
                        es.getProficiency());

                result.add(dto);

            }

        }

        return result;

    }

}