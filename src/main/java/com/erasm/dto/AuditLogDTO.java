package com.erasm.dto;

public class AuditLogDTO {

    private String action;

    private String performedBy;

    private String description;

    public AuditLogDTO() {
    }

    public AuditLogDTO(String action,
                       String performedBy,
                       String description) {

        this.action = action;
        this.performedBy = performedBy;
        this.description = description;
    }

    public String getAction() {
        return action;
    }

    public void setAction(String action) {
        this.action = action;
    }

    public String getPerformedBy() {
        return performedBy;
    }

    public void setPerformedBy(String performedBy) {
        this.performedBy = performedBy;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

}