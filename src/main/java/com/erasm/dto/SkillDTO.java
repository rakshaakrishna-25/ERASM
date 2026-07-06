package com.erasm.dto;

import jakarta.validation.constraints.NotBlank;

public class SkillDTO {

    @NotBlank
    private String skillName;

    @NotBlank
    private String skillCategory;

    @NotBlank
    private String description;

    @NotBlank
    private String status;

    public SkillDTO() {
    }

    public SkillDTO(String skillName,
                    String skillCategory,
                    String description,
                    String status) {

        this.skillName = skillName;
        this.skillCategory = skillCategory;
        this.description = description;
        this.status = status;
    }

    public String getSkillName() {
        return skillName;
    }

    public void setSkillName(String skillName) {
        this.skillName = skillName;
    }

    public String getSkillCategory() {
        return skillCategory;
    }

    public void setSkillCategory(String skillCategory) {
        this.skillCategory = skillCategory;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

}