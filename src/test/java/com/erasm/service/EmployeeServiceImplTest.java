package com.erasm.service;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.erasm.dto.EmployeeDTO;
import com.erasm.entity.Employee;
import com.erasm.entity.User;
import com.erasm.repository.EmployeeRepository;
import com.erasm.repository.UserRepository;
import com.erasm.service.impl.EmployeeServiceImpl;

@ExtendWith(MockitoExtension.class)
class EmployeeServiceImplTest {

    @Mock
    EmployeeRepository employeeRepository;

    @Mock
    UserRepository userRepository;
    
    @Mock
    private AuditLogService auditLogService;

    @InjectMocks
    EmployeeServiceImpl employeeService;

    @Test
    void addEmployee_ShouldSaveEmployee() {

        EmployeeDTO dto = new EmployeeDTO();

        dto.setEmployeeCode("EMP101");
        dto.setDepartment("ISE");
        dto.setDesignation("Developer");
        dto.setExperience(2.0);
        dto.setEmploymentStatus("ACTIVE");
        dto.setUserId(1L);

        User user = new User();
        user.setUserId(1L);

        when(userRepository.findById(1L))
                .thenReturn(Optional.of(user));

        when(employeeRepository.findByEmployeeCode("EMP101"))
                .thenReturn(Optional.empty());

        when(employeeRepository.save(any(Employee.class)))
                .thenAnswer(i -> i.getArgument(0));

        Employee employee = employeeService.addEmployee(dto);

        assertNotNull(employee);

    }

}