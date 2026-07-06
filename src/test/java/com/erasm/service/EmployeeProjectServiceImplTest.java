package com.erasm.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.erasm.dto.EmployeeProjectDTO;
import com.erasm.dto.ReallocationDTO;
import com.erasm.entity.Employee;
import com.erasm.entity.EmployeeProject;
import com.erasm.entity.Project;
import com.erasm.repository.EmployeeProjectRepository;
import com.erasm.repository.EmployeeRepository;
import com.erasm.repository.ProjectRepository;
import com.erasm.service.impl.EmployeeProjectServiceImpl;
import com.erasm.service.AuditLogService;

@ExtendWith(MockitoExtension.class)
class EmployeeProjectServiceImplTest {

    @Mock
    private EmployeeProjectRepository employeeProjectRepository;

    @Mock
    private EmployeeRepository employeeRepository;

    @Mock
    private ProjectRepository projectRepository;

    @Mock
    private AuditLogService auditLogService;

    @InjectMocks
    private EmployeeProjectServiceImpl employeeProjectService;

    @Test
    void allocateEmployee_ShouldSaveAllocation() {

        Employee employee = new Employee();
        employee.setEmployeeId(1L);
        employee.setEmployeeCode("EMP001");

        Project project = new Project();
        project.setProjectId(1L);
        project.setProjectCode("PR001");

        EmployeeProjectDTO dto = new EmployeeProjectDTO();
        dto.setEmployeeId(1L);
        dto.setProjectId(1L);
        dto.setAllocationDate(LocalDate.now());
        dto.setAllocationStatus("ACTIVE");
        dto.setAllocationPercentage(50);

        when(employeeRepository.findById(1L))
                .thenReturn(Optional.of(employee));

        when(projectRepository.findById(1L))
                .thenReturn(Optional.of(project));

        when(employeeProjectRepository.findAll())
                .thenReturn(new ArrayList<>());

        when(employeeProjectRepository.findByEmployee(employee))
                .thenReturn(new ArrayList<>());

        when(employeeProjectRepository.save(any(EmployeeProject.class)))
                .thenAnswer(i -> i.getArgument(0));

        EmployeeProject allocation =
                employeeProjectService.allocateEmployee(dto);

        assertNotNull(allocation);

        assertEquals(50,
                allocation.getAllocationPercentage());

        verify(employeeProjectRepository)
                .save(any(EmployeeProject.class));
    }

    @Test
    void updateAllocation_ShouldUpdateAllocation() {

        Employee employee = new Employee();
        employee.setEmployeeId(1L);

        Project project = new Project();
        project.setProjectId(1L);

        EmployeeProject allocation = new EmployeeProject();
        allocation.setAssignmentId(1L);

        EmployeeProjectDTO dto = new EmployeeProjectDTO();

        dto.setEmployeeId(1L);
        dto.setProjectId(1L);
        dto.setAllocationDate(LocalDate.now());
        dto.setAllocationStatus("ACTIVE");

        when(employeeProjectRepository.findById(1L))
                .thenReturn(Optional.of(allocation));

        when(employeeRepository.findById(1L))
                .thenReturn(Optional.of(employee));

        when(projectRepository.findById(1L))
                .thenReturn(Optional.of(project));

        when(employeeProjectRepository.save(any(EmployeeProject.class)))
                .thenAnswer(i -> i.getArgument(0));

        EmployeeProject updated =
                employeeProjectService.updateAllocation(1L, dto);

        assertEquals("ACTIVE",
                updated.getAllocationStatus());
    }

    @Test
    void releaseEmployee_ShouldReleaseEmployee() {

        Employee employee = new Employee();
        employee.setEmployeeCode("EMP001");

        EmployeeProject allocation = new EmployeeProject();
        allocation.setAssignmentId(1L);
        allocation.setEmployee(employee);

        when(employeeProjectRepository.findById(1L))
                .thenReturn(Optional.of(allocation));

        when(employeeProjectRepository.save(any(EmployeeProject.class)))
                .thenAnswer(i -> i.getArgument(0));

        EmployeeProject released =
                employeeProjectService.releaseEmployee(1L);

        assertEquals("RELEASED",
                released.getAllocationStatus());
    }

    @Test
    void reallocateEmployee_ShouldReallocateEmployee() {

        Employee employee = new Employee();
        employee.setEmployeeCode("EMP001");

        Project project = new Project();
        project.setProjectId(2L);

        EmployeeProject allocation = new EmployeeProject();
        allocation.setAssignmentId(1L);
        allocation.setEmployee(employee);

        ReallocationDTO dto = new ReallocationDTO();
        dto.setNewProjectId(2L);
        dto.setAllocationPercentage(75);

        when(employeeProjectRepository.findById(1L))
                .thenReturn(Optional.of(allocation));

        when(projectRepository.findById(2L))
                .thenReturn(Optional.of(project));

        when(employeeProjectRepository.save(any(EmployeeProject.class)))
                .thenAnswer(i -> i.getArgument(0));

        EmployeeProject updated =
                employeeProjectService.reallocateEmployee(1L, dto);

        assertEquals(75,
                updated.getAllocationPercentage());
    }

    @Test
    void deleteAllocation_ShouldDeleteAllocation() {

        EmployeeProject allocation = new EmployeeProject();
        allocation.setAssignmentId(1L);

        when(employeeProjectRepository.findById(1L))
                .thenReturn(Optional.of(allocation));

        employeeProjectService.deleteAllocation(1L);

        verify(employeeProjectRepository)
                .delete(allocation);
    }

}