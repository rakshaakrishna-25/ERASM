package com.erasm.dto;

public class EmployeeMatchDTO {

    private Long employeeId;

    private String employeeCode;

    private String employeeName;

    private String department;

    private String designation;

    private String skillName;

    private Double yearsOfExperience;

    private String proficiency;

    public EmployeeMatchDTO() {
    }

    public EmployeeMatchDTO(Long employeeId,
                            String employeeCode,
                            String employeeName,
                            String department,
                            String designation,
                            String skillName,
                            Double yearsOfExperience,
                            String proficiency) {

        this.employeeId = employeeId;
        this.employeeCode = employeeCode;
        this.employeeName = employeeName;
        this.department = department;
        this.designation = designation;
        this.skillName = skillName;
        this.yearsOfExperience = yearsOfExperience;
        this.proficiency = proficiency;

    }

    public Long getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(Long employeeId) {
        this.employeeId = employeeId;
    }

    public String getEmployeeCode() {
        return employeeCode;
    }

    public void setEmployeeCode(String employeeCode) {
        this.employeeCode = employeeCode;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getDesignation() {
        return designation;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }

    public String getSkillName() {
        return skillName;
    }

    public void setSkillName(String skillName) {
        this.skillName = skillName;
    }

    public Double getYearsOfExperience() {
        return yearsOfExperience;
    }

    public void setYearsOfExperience(Double yearsOfExperience) {
        this.yearsOfExperience = yearsOfExperience;
    }

    public String getProficiency() {
        return proficiency;
    }

    public void setProficiency(String proficiency) {
        this.proficiency = proficiency;
    }

}