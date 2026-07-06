package com.erasm.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.erasm.dto.EmployeeProjectDTO;
import com.erasm.dto.ReallocationDTO;
import com.erasm.entity.EmployeeProject;
import com.erasm.service.EmployeeProjectService;

@RestController
@RequestMapping("/api/employee-projects")
public class EmployeeProjectController {

    @Autowired
    private EmployeeProjectService employeeProjectService;

    // Allocate Employee
    @PreAuthorize("hasAnyAuthority('ADMIN','DELIVERY_MANAGER')")
    @PostMapping
    public EmployeeProject allocateEmployee(@RequestBody EmployeeProjectDTO dto) {

        return employeeProjectService.allocateEmployee(dto);

    }

    // Get All Allocations
    @GetMapping
    public List<EmployeeProject> getAllAllocations() {

        return employeeProjectService.getAllAllocations();

    }

    // Get Allocation By ID
    @GetMapping("/{id}")
    public EmployeeProject getAllocationById(@PathVariable Long id) {

        return employeeProjectService.getAllocationById(id);

    }

    // Update Allocation
    @PreAuthorize("hasAnyAuthority('ADMIN','DELIVERY_MANAGER')")
    @PutMapping("/{id}")
    public EmployeeProject updateAllocation(
            @PathVariable Long id,
            @RequestBody EmployeeProjectDTO dto) {

        return employeeProjectService.updateAllocation(id, dto);

    }

    // Delete Allocation
    @PreAuthorize("hasAuthority('ADMIN')")
    @DeleteMapping("/{id}")
    public String deleteAllocation(@PathVariable Long id) {

        employeeProjectService.deleteAllocation(id);

        return "Employee Allocation Deleted Successfully";

    }

    // Reallocate Employee
    @PreAuthorize("hasAnyAuthority('ADMIN','DELIVERY_MANAGER')")
    @PutMapping("/reallocate/{allocationId}")
    public EmployeeProject reallocateEmployee(
            @PathVariable Long allocationId,
            @RequestBody ReallocationDTO dto) {

        return employeeProjectService.reallocateEmployee(allocationId, dto);

    }
    
    @PreAuthorize("hasAnyAuthority('ADMIN','DELIVERY_MANAGER')")
    @PutMapping("/release/{id}")
    public EmployeeProject releaseEmployee(@PathVariable Long id) {

        return employeeProjectService.releaseEmployee(id);

    }

}