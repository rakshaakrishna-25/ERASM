package com.erasm.dto;

public class ReportDTO {

    private String employeeCode;

    private String employeeName;

    private String department;

    private String designation;

    private String skillName;

    private Double experience;

    public ReportDTO() {
    }

    public ReportDTO(String employeeCode,
                     String employeeName,
                     String department,
                     String designation,
                     String skillName,
                     Double experience) {

        this.employeeCode = employeeCode;
        this.employeeName = employeeName;
        this.department = department;
        this.designation = designation;
        this.skillName = skillName;
        this.experience = experience;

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

    public Double getExperience() {
        return experience;
    }

    public void setExperience(Double experience) {
        this.experience = experience;
    }

}