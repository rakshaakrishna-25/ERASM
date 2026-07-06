	package com.erasm.entity;

import com.erasm.enums.RequestStatus;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;

import jakarta.persistence.*;

@Entity
@Table(name = "resource_requests")
public class ResourceRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long requestId;

    @ManyToOne
    @JoinColumn(name = "project_id")
    private Project project;

    @ManyToOne
    @JoinColumn(name = "skill_id")
    private Skill skill;

    @Column(nullable = false)
    private Integer requiredEmployees;

    @Column(nullable = false)
    private Double minimumExperience;

    @Enumerated(EnumType.STRING)
    private RequestStatus requestStatus;

    public ResourceRequest() {
    }

    public ResourceRequest(Long requestId,
                           Project project,
                           Skill skill,
                           Integer requiredEmployees,
                           Double minimumExperience,
                           RequestStatus requestStatus) {

        this.requestId = requestId;
        this.project = project;
        this.skill = skill;
        this.requiredEmployees = requiredEmployees;
        this.minimumExperience = minimumExperience;
        this.requestStatus = requestStatus;
    }

    public Long getRequestId() {
        return requestId;
    }

    public void setRequestId(Long requestId) {
        this.requestId = requestId;
    }

    public Project getProject() {
        return project;
    }

    public void setProject(Project project) {
        this.project = project;
    }

    public Skill getSkill() {
        return skill;
    }

    public void setSkill(Skill skill) {
        this.skill = skill;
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