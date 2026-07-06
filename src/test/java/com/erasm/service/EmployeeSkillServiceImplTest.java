package com.erasm.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.erasm.dto.EmployeeSkillDTO;
import com.erasm.entity.Employee;
import com.erasm.entity.EmployeeSkill;
import com.erasm.entity.Skill;
import com.erasm.repository.EmployeeRepository;
import com.erasm.repository.EmployeeSkillRepository;
import com.erasm.repository.SkillRepository;
import com.erasm.service.impl.EmployeeSkillServiceImpl;

@ExtendWith(MockitoExtension.class)
class EmployeeSkillServiceImplTest {

    @Mock
    private EmployeeRepository employeeRepository;

    @Mock
    private SkillRepository skillRepository;

    @Mock
    private EmployeeSkillRepository employeeSkillRepository;

    @InjectMocks
    private EmployeeSkillServiceImpl employeeSkillService;

    @Test
    void assignSkill_ShouldSaveEmployeeSkill() {

        Employee employee = new Employee();
        employee.setEmployeeId(1L);

        Skill skill = new Skill();
        skill.setSkillId(1L);

        EmployeeSkillDTO dto = new EmployeeSkillDTO();

        dto.setEmployeeId(1L);
        dto.setSkillId(1L);
        dto.setProficiency("Advanced");
        dto.setYearsOfExperience(3.0);
        dto.setCertified(true);

        when(employeeRepository.findById(1L))
                .thenReturn(Optional.of(employee));

        when(skillRepository.findById(1L))
                .thenReturn(Optional.of(skill));

        when(employeeSkillRepository.save(any(EmployeeSkill.class)))
                .thenAnswer(i -> i.getArgument(0));

        EmployeeSkill saved =
                employeeSkillService.assignSkill(dto);

        assertNotNull(saved);

        assertEquals("Advanced",
                saved.getProficiency());

        verify(employeeSkillRepository)
                .save(any(EmployeeSkill.class));
    }

    @Test
    void getEmployeeSkills_ShouldReturnEmployeeSkills() {

        Employee employee = new Employee();
        employee.setEmployeeId(1L);

        EmployeeSkill skill1 = new EmployeeSkill();
        EmployeeSkill skill2 = new EmployeeSkill();

        when(employeeRepository.findById(1L))
                .thenReturn(Optional.of(employee));

        when(employeeSkillRepository.findByEmployee(employee))
                .thenReturn(Arrays.asList(skill1, skill2));

        List<EmployeeSkill> skills =
                employeeSkillService.getEmployeeSkills(1L);

        assertEquals(2, skills.size());
    }

    @Test
    void updateEmployeeSkill_ShouldUpdateEmployeeSkill() {

        EmployeeSkill employeeSkill = new EmployeeSkill();

        employeeSkill.setEmployeeSkillId(1L);

        EmployeeSkillDTO dto = new EmployeeSkillDTO();

        dto.setProficiency("Expert");
        dto.setYearsOfExperience(5.0);
        dto.setCertified(true);

        when(employeeSkillRepository.findById(1L))
                .thenReturn(Optional.of(employeeSkill));

        when(employeeSkillRepository.save(any(EmployeeSkill.class)))
                .thenAnswer(i -> i.getArgument(0));

        EmployeeSkill updated =
                employeeSkillService.updateEmployeeSkill(1L, dto);

        assertEquals("Expert",
                updated.getProficiency());

        verify(employeeSkillRepository)
                .save(any(EmployeeSkill.class));
    }

    @Test
    void deleteEmployeeSkill_ShouldDeleteEmployeeSkill() {

        EmployeeSkill employeeSkill = new EmployeeSkill();

        employeeSkill.setEmployeeSkillId(1L);

        when(employeeSkillRepository.findById(1L))
                .thenReturn(Optional.of(employeeSkill));

        employeeSkillService.deleteEmployeeSkill(1L);

        verify(employeeSkillRepository)
                .delete(employeeSkill);
    }

}