package com.erasm.service;

import java.util.List;

import com.erasm.dto.EmployeeDTO;
import com.erasm.entity.Employee;

public interface EmployeeService {

    Employee addEmployee(EmployeeDTO dto);

    List<Employee> getAllEmployees();

    Employee getEmployeeById(Long id);

    Employee updateEmployee(Long id, EmployeeDTO dto);

    void deleteEmployee(Long id);

}