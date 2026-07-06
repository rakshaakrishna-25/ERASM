package com.erasm.service.impl;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.erasm.dto.EmployeeProjectDTO;
import com.erasm.dto.ReallocationDTO;
import com.erasm.entity.Employee;
import com.erasm.entity.EmployeeProject;
import com.erasm.entity.Project;
import com.erasm.repository.EmployeeProjectRepository;
import com.erasm.repository.EmployeeRepository;
import com.erasm.repository.ProjectRepository;
import com.erasm.service.AuditLogService;
import com.erasm.service.EmployeeProjectService;

@Service
public class EmployeeProjectServiceImpl implements EmployeeProjectService {

    @Autowired
    private EmployeeProjectRepository employeeProjectRepository;

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private ProjectRepository projectRepository;
    
    @Autowired
    private AuditLogService auditLogService;
    
    private static final Logger logger =
            LoggerFactory.getLogger(EmployeeProjectServiceImpl.class);

    @Override
    public EmployeeProject allocateEmployee(EmployeeProjectDTO dto) {

        Employee employee = employeeRepository.findById(dto.getEmployeeId())
                .orElseThrow(() -> new RuntimeException("Employee Not Found"));

        Project project = projectRepository.findById(dto.getProjectId())
                .orElseThrow(() -> new RuntimeException("Project Not Found"));

        // Business Rule
        boolean alreadyAllocated = employeeProjectRepository.findAll()
                .stream()
                .anyMatch(ep ->
                        ep.getEmployee().getEmployeeId().equals(dto.getEmployeeId()) &&
                        ep.getProject().getProjectId().equals(dto.getProjectId()));

        if (alreadyAllocated) {
            throw new RuntimeException("Employee is already allocated to this project.");
        }
        
        List<EmployeeProject> allocations =
                employeeProjectRepository.findByEmployee(employee);

        int totalAllocation = 0;

        for (EmployeeProject ep : allocations) {

            totalAllocation += ep.getAllocationPercentage();

        }

        if (totalAllocation + dto.getAllocationPercentage() > 100) {

            throw new RuntimeException(
                    "Employee allocation exceeds 100%");

        }

        EmployeeProject allocation = new EmployeeProject();
        
        allocation.setAllocationPercentage(
                dto.getAllocationPercentage());

        allocation.setEmployee(employee);
        allocation.setProject(project);
        allocation.setAllocationPercentage(
                dto.getAllocationPercentage());
        
        allocation.setAllocationDate(dto.getAllocationDate());
        allocation.setAllocationStatus(dto.getAllocationStatus());
        
        logger.info("Allocating Employee");

        EmployeeProject savedAllocation =
                employeeProjectRepository.save(allocation);
        
        logger.info("Employee Allocated Successfully");


        auditLogService.logAction(
                "ALLOCATE_EMPLOYEE",
                "Manager",
                "Allocated Employee "
                + employee.getEmployeeCode()
                + " to Project "
                + project.getProjectCode()
        );

        return savedAllocation;
    }

    @Override
    public List<EmployeeProject> getAllAllocations() {
        return employeeProjectRepository.findAll();
    }

    @Override
    public EmployeeProject getAllocationById(Long id) {

        return employeeProjectRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Allocation Not Found"));

    }

    @Override
    public EmployeeProject updateAllocation(Long id, EmployeeProjectDTO dto) {

        EmployeeProject allocation = employeeProjectRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Allocation Not Found"));

        Employee employee = employeeRepository.findById(dto.getEmployeeId())
                .orElseThrow(() -> new RuntimeException("Employee Not Found"));

        Project project = projectRepository.findById(dto.getProjectId())
                .orElseThrow(() -> new RuntimeException("Project Not Found"));

        allocation.setEmployee(employee);
        allocation.setProject(project);
        allocation.setAllocationDate(dto.getAllocationDate());
        allocation.setAllocationStatus(dto.getAllocationStatus());
        
        allocation.setAllocationPercentage(
                dto.getAllocationPercentage());

        logger.info("Updating Allocation");

        EmployeeProject updatedAllocation =
                employeeProjectRepository.save(allocation);

        logger.info("Allocation Updated Successfully");

        auditLogService.logAction(
                "UPDATE_ALLOCATION",
                "Admin",
                "Updated Allocation"
        );

        return updatedAllocation;

    }

    @Override
    public void deleteAllocation(Long id) {

        EmployeeProject allocation = employeeProjectRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Allocation Not Found"));
        logger.warn("Deleting Allocation");

        employeeProjectRepository.delete(allocation);
        
        logger.info("Allocation Deleted Successfully");

        auditLogService.logAction(
                "DELETE_ALLOCATION",
                "Admin",
                "Deleted Allocation"
        );

    }
    @Override
    public EmployeeProject releaseEmployee(Long allocationId) {

        EmployeeProject allocation =
                employeeProjectRepository.findById(allocationId)	
                .orElseThrow(() ->
                        new RuntimeException("Allocation Not Found"));

        allocation.setAllocationStatus("RELEASED");
        
        EmployeeProject released =
                employeeProjectRepository.save(allocation);

        auditLogService.logAction(
                "RELEASE_EMPLOYEE",
                "Manager",
                "Released Employee "
                + allocation.getEmployee().getEmployeeCode()
        );

        return released;

      //  return employeeProjectRepository.save(allocation);

    }
    
    @Override
    public EmployeeProject reallocateEmployee(Long allocationId,
                                              ReallocationDTO dto) {

        EmployeeProject allocation =
                employeeProjectRepository.findById(allocationId)
                .orElseThrow(() ->
                        new RuntimeException("Allocation Not Found"));

        Project newProject =
                projectRepository.findById(dto.getNewProjectId())
                .orElseThrow(() ->
                        new RuntimeException("Project Not Found"));

        allocation.setProject(newProject);

        allocation.setAllocationPercentage(
                dto.getAllocationPercentage());

        allocation.setAllocationStatus("ACTIVE");
        
        logger.info("Reallocating Employee");

        EmployeeProject saved =
                employeeProjectRepository.save(allocation);
        
        logger.info("Employee Reallocated Successfully");


        auditLogService.logAction(
                "REALLOCATE_EMPLOYEE",
                "Manager",
                "Reallocated Employee "
                + allocation.getEmployee().getEmployeeCode()
        );

        return saved;
        
        //return employeeProjectRepository.save(allocation);

    }
    

}