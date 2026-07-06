package com.erasm.service;

import java.util.List;

import com.erasm.dto.ReportDTO;
import com.erasm.entity.Project;
import com.erasm.entity.ResourceRequest;

public interface ReportService {

    List<ReportDTO> getEmployeesBySkill(String skillName);

    List<Project> getProjectsByStatus(String status);

    List<ResourceRequest> getPendingRequests();

}