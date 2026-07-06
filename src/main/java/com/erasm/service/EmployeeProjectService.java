package com.erasm.service;

import java.util.List;
import com.erasm.dto.ReallocationDTO;

import com.erasm.dto.EmployeeProjectDTO;
import com.erasm.entity.EmployeeProject;

public interface EmployeeProjectService {

    EmployeeProject allocateEmployee(EmployeeProjectDTO dto);

    List<EmployeeProject> getAllAllocations();

    EmployeeProject getAllocationById(Long id);

    EmployeeProject updateAllocation(Long id, EmployeeProjectDTO dto);

    void deleteAllocation(Long id);
    
    EmployeeProject releaseEmployee(Long allocationId);
    
    EmployeeProject reallocateEmployee(Long allocationId,
            ReallocationDTO dto);

}