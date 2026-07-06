package com.erasm.dto;

import com.erasm.enums.RequestStatus;

public class ResourceRequestDTO {

    private Long projectId;

    private Long skillId;

    private Integer requiredEmployees;

    private Double minimumExperience;

    private RequestStatus requestStatus;

    public ResourceRequestDTO() {
    }

    public ResourceRequestDTO(Long projectId,
                              Long skillId,
                              Integer requiredEmployees,
                              Double minimumExperience,
                              RequestStatus requestStatus) {

        this.projectId = projectId;
        this.skillId = skillId;
        this.requiredEmployees = requiredEmployees;
        this.minimumExperience = minimumExperience;
        this.requestStatus = requestStatus;
    }

    public Long getProjectId() {
        return projectId;
    }

    public void setProjectId(Long projectId) {
        this.projectId = projectId;
    }

    public Long getSkillId() {
        return skillId;
    }

    public void setSkillId(Long skillId) {
        this.skillId = skillId;
    }

    public Integer getRequiredEmployees() {
        return requiredEmployees;
    }

    public void setRequiredEmployees(Integer requiredEmployees) {
        this.requiredEmployees = requiredEmployees;
    }

    public Double getMinimumExperience() {
        return minimumExperience;
    }

    public void setMinimumExperience(Double minimumExperience) {
        this.minimumExperience = minimumExperience;
    }

    public RequestStatus getRequestStatus() {
        return requestStatus;
    }

    public void setRequestStatus(RequestStatus requestStatus) {
        this.requestStatus = requestStatus;
    }

}