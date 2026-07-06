package com.erasm.service;

import java.util.List;

import com.erasm.dto.EmployeeSkillDTO;
import com.erasm.entity.EmployeeSkill;

public interface EmployeeSkillService {

    EmployeeSkill assignSkill(EmployeeSkillDTO employeeSkillDTO);

    List<EmployeeSkill> getEmployeeSkills(Long employeeId);

    EmployeeSkill updateEmployeeSkill(Long id,
                                      EmployeeSkillDTO employeeSkillDTO);

    void deleteEmployeeSkill(Long id);

}