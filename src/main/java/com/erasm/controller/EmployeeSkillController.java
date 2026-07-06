package com.erasm.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.erasm.dto.EmployeeSkillDTO;
import com.erasm.entity.EmployeeSkill;
import com.erasm.service.EmployeeSkillService;

@RestController
@RequestMapping("/api/employee-skills")
public class EmployeeSkillController {

    @Autowired
    private EmployeeSkillService employeeSkillService;

    @PostMapping
    public EmployeeSkill assignSkill(
            @RequestBody EmployeeSkillDTO dto){

        return employeeSkillService.assignSkill(dto);

    }

    @GetMapping("/{employeeId}")
    public List<EmployeeSkill> getEmployeeSkills(
            @PathVariable Long employeeId){

        return employeeSkillService.getEmployeeSkills(employeeId);

    }

    @PutMapping("/{id}")
    public EmployeeSkill updateEmployeeSkill(
            @PathVariable Long id,
            @RequestBody EmployeeSkillDTO dto){

        return employeeSkillService.updateEmployeeSkill(id, dto);

    }

    @DeleteMapping("/{id}")
    public String deleteEmployeeSkill(
            @PathVariable Long id){

        employeeSkillService.deleteEmployeeSkill(id);

        return "Employee Skill Deleted Successfully";

    }

}