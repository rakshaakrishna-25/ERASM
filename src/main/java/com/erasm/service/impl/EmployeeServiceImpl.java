package com.erasm.service.impl;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.erasm.dto.EmployeeDTO;
import com.erasm.entity.Employee;
import com.erasm.entity.User;
import com.erasm.repository.EmployeeRepository;
import com.erasm.repository.UserRepository;
import com.erasm.service.AuditLogService;
import com.erasm.service.EmployeeService;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private AuditLogService auditLogService;
    
    private static final Logger logger =
            LoggerFactory.getLogger(EmployeeServiceImpl.class);
    
    

    @Override
    public Employee addEmployee(EmployeeDTO dto) {

        if (employeeRepository.findByEmployeeCode(dto.getEmployeeCode()).isPresent()) {
            throw new RuntimeException("Employee Code Already Exists");
        }

        User user = userRepository.findById(dto.getUserId())
                .orElseThrow(() -> new RuntimeException("User Not Found"));

        Employee employee = new Employee();

        employee.setEmployeeCode(dto.getEmployeeCode());
        employee.setDepartment(dto.getDepartment());
        employee.setDesignation(dto.getDesignation());
        employee.setExperience(dto.getExperience());
        employee.setEmploymentStatus(dto.getEmploymentStatus());
        employee.setUser(user);

        logger.info("Creating Employee : {}", dto.getEmployeeCode());
        
        Employee savedEmployee = employeeRepository.save(employee);
        
        logger.info("Employee Created Successfully : {}", savedEmployee.getEmployeeCode());

        auditLogService.logAction(
                "CREATE_EMPLOYEE",
                "Admin",
                "Created Employee " + savedEmployee.getEmployeeCode()
        );

        return savedEmployee;
    }

    @Override
    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }

    @Override
    public Employee getEmployeeById(Long id) {

        return employeeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee Not Found"));
    }

    @Override
    public Employee updateEmployee(Long id, EmployeeDTO dto) {

        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee Not Found"));

        User user = userRepository.findById(dto.getUserId())
                .orElseThrow(() -> new RuntimeException("User Not Found"));

        employee.setEmployeeCode(dto.getEmployeeCode());
        employee.setDepartment(dto.getDepartment());
        employee.setDesignation(dto.getDesignation());
        employee.setExperience(dto.getExperience());
        employee.setEmploymentStatus(dto.getEmploymentStatus());
        employee.setUser(user);
        
        logger.info("Updating Employee : {}", employee.getEmployeeCode());

        return employeeRepository.save(employee);
    }

    @Override
    public void deleteEmployee(Long id) {
  
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee Not Found"));
        
        logger.warn("Deleting Employee : {}", employee.getEmployeeCode());

        employeeRepository.delete(employee);
        
        logger.info("Employee Deleted Successfully");
    }
    
    
}