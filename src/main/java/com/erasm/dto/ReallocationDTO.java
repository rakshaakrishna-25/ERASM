package com.erasm.dto;

public class ReallocationDTO {

    private Long newProjectId;

    private Integer allocationPercentage;

    public ReallocationDTO() {
    }

    public ReallocationDTO(Long newProjectId,
                           Integer allocationPercentage) {

        this.newProjectId = newProjectId;
        this.allocationPercentage = allocationPercentage;
    }

    public Long getNewProjectId() {
        return newProjectId;
    }

    public void setNewProjectId(Long newProjectId) {
        this.newProjectId = newProjectId;
    }

    public Integer getAllocationPercentage() {
        return allocationPercentage;
    }

    public void setAllocationPercentage(Integer allocationPercentage) {
        this.allocationPercentage = allocationPercentage;
    }

}