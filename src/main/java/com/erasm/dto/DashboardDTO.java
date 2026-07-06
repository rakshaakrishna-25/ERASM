package com.erasm.dto;

public class DashboardDTO {

    private Long totalEmployees;

    private Long totalProjects;

    private Long totalSkills;

    private Long pendingRequests;

    private Long allocatedEmployees;

    private Long activeProjects;

    public DashboardDTO() {
    }

    public DashboardDTO(Long totalEmployees,
                        Long totalProjects,
                        Long totalSkills,
                        Long pendingRequests,
                        Long allocatedEmployees,
                        Long activeProjects) {

        this.totalEmployees = totalEmployees;
        this.totalProjects = totalProjects;
        this.totalSkills = totalSkills;
        this.pendingRequests = pendingRequests;
        this.allocatedEmployees = allocatedEmployees;
        this.activeProjects = activeProjects;

    }

    public Long getTotalEmployees() {
        return totalEmployees;
    }

    public void setTotalEmployees(Long totalEmployees) {
        this.totalEmployees = totalEmployees;
    }

    public Long getTotalProjects() {
        return totalProjects;
    }

    public void setTotalProjects(Long totalProjects) {
        this.totalProjects = totalProjects;
    }

    public Long getTotalSkills() {
        return totalSkills;
    }

    public void setTotalSkills(Long totalSkills) {
        this.totalSkills = totalSkills;
    }

    public Long getPendingRequests() {
        return pendingRequests;
    }

    public void setPendingRequests(Long pendingRequests) {
        this.pendingRequests = pendingRequests;
    }

    public Long getAllocatedEmployees() {
        return allocatedEmployees;
    }

    public void setAllocatedEmployees(Long allocatedEmployees) {
        this.allocatedEmployees = allocatedEmployees;
    }

    public Long getActiveProjects() {
        return activeProjects;
    }

    public void setActiveProjects(Long activeProjects) {
        this.activeProjects = activeProjects;
    }

}