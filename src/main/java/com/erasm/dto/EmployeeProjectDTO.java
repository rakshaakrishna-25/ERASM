package com.erasm.dto;

import java.time.LocalDate;

public class EmployeeProjectDTO {

    private Long employeeId;

    private Long projectId;

    private LocalDate allocationDate;

    private String allocationStatus;
    
    private Integer allocationPercentage;

    public EmployeeProjectDTO() {
    }

    public EmployeeProjectDTO(Long employeeId,
                              Long projectId,
                              LocalDate allocationDate,
                              String allocationStatus,Integer allocationPercentage) {

        this.employeeId = employeeId;
        this.projectId = projectId;
        this.allocationDate = allocationDate;
        this.allocationStatus = allocationStatus;
        this.allocationPercentage= allocationPercentage;
    }

    public Long getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(Long employeeId) {
        this.employeeId = employeeId;
    }

    public Long getProjectId() {
        return projectId;
    }

    public void setProjectId(Long projectId) {
        this.projectId = projectId;
    }

    public LocalDate getAllocationDate() {
        return allocationDate;
    }

    public void setAllocationDate(LocalDate allocationDate) {
        this.allocationDate = allocationDate;
    }

    public String getAllocationStatus() {
        return allocationStatus;
    }

    public void setAllocationStatus(String allocationStatus) {
        this.allocationStatus = allocationStatus;
    }

	public Integer getAllocationPercentage() {
		return allocationPercentage;
	}

	public void setAllocationPercentage(Integer allocationPercentage) {
		this.allocationPercentage = allocationPercentage;
	}
    
}