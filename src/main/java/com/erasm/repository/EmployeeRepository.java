package com.erasm.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.erasm.entity.Employee;

public interface EmployeeRepository
        extends JpaRepository<Employee, Long>{

    Optional<Employee> findByEmployeeCode(String employeeCode);

}