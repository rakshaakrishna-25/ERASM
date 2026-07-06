package com.erasm.dto;

import java.time.LocalDate;

public class ProjectDTO {

    private String projectCode;
    private String projectName;
    private String clientName;
    private String description;
    private LocalDate startDate;
    private LocalDate endDate;
    private String status;

    public ProjectDTO() {
    }

    public ProjectDTO(String projectCode, String projectName,
                      String clientName, String description,
                      LocalDate startDate, LocalDate endDate,
                      String status) {
        this.projectCode = projectCode;
        this.projectName = projectName;
        this.clientName = clientName;
        this.description = description;
        this.startDate = startDate;
        this.endDate = endDate;
        this.status = status;
    }

	public String getProjectCode() {
		return projectCode;
	}

	public void setProjectCode(String projectCode) {
		this.projectCode = projectCode;
	}

	public String getProjectName() {
		return projectName;
	}

	public void setProjectName(String projectName) {
		this.projectName = projectName;
	}

	public String getClientName() {
		return clientName;
	}

	public void setClientName(String clientName) {
		this.clientName = clientName;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public LocalDate getStartDate() {
		return startDate;
	}

	public void setStartDate(LocalDate startDate) {
		this.startDate = startDate;
	}

	public LocalDate getEndDate() {
		return endDate;
	}

	public void setEndDate(LocalDate endDate) {
		this.endDate = endDate;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

    // Generate all getters and setters
}