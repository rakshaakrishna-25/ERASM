package com.erasm.dto;

public class EmployeeSkillDTO {

    private Long employeeId;

    private Long skillId;

    private String proficiency;

    private Double yearsOfExperience;

    private Boolean certified;

    public EmployeeSkillDTO() {
    }

    public EmployeeSkillDTO(Long employeeId,
                            Long skillId,
                            String proficiency,
                            Double yearsOfExperience,
                            Boolean certified) {

        this.employeeId = employeeId;
        this.skillId = skillId;
        this.proficiency = proficiency;
        this.yearsOfExperience = yearsOfExperience;
        this.certified = certified;
    }

    public Long getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(Long employeeId) {
        this.employeeId = employeeId;
    }

    public Long getSkillId() {
        return skillId;
    }

    public void setSkillId(Long skillId) {
        this.skillId = skillId;
    }

    public String getProficiency() {
        return proficiency;
    }

    public void setProficiency(String proficiency) {
        this.proficiency = proficiency;
    }

    public Double getYearsOfExperience() {
        return yearsOfExperience;
    }

    public void setYearsOfExperience(Double yearsOfExperience) {
        this.yearsOfExperience = yearsOfExperience;
    }

    public Boolean getCertified() {
        return certified;
    }

    public void setCertified(Boolean certified) {
        this.certified = certified;
    }

}