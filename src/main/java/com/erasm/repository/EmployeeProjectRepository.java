package com.erasm.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.erasm.entity.Employee;
import com.erasm.entity.EmployeeProject;

public interface EmployeeProjectRepository
        extends JpaRepository<EmployeeProject, Long>{

    long countByAllocationStatus(String allocationStatus);
    List<EmployeeProject> findByEmployee(Employee employee);

}