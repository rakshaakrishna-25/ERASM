package com.erasm.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.erasm.dto.DashboardDTO;
import com.erasm.repository.EmployeeProjectRepository;
import com.erasm.repository.EmployeeRepository;
import com.erasm.repository.ProjectRepository;
import com.erasm.repository.ResourceRequestRepository;
import com.erasm.repository.SkillRepository;
import com.erasm.service.DashboardService;

@Service
public class DashboardServiceImpl implements DashboardService {

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private ProjectRepository projectRepository;

    @Autowired
    private SkillRepository skillRepository;

    @Autowired
    private ResourceRequestRepository requestRepository;

    @Autowired
    private EmployeeProjectRepository employeeProjectRepository;

    @Override
    public DashboardDTO getDashboard() {

        DashboardDTO dto = new DashboardDTO();

        dto.setTotalEmployees(employeeRepository.count());

        dto.setTotalProjects(projectRepository.count());

        dto.setTotalSkills(skillRepository.count());

        dto.setPendingRequests(
                requestRepository.countByRequestStatus("PENDING"));

        dto.setAllocatedEmployees(
                employeeProjectRepository.countByAllocationStatus("ALLOCATED"));

        dto.setActiveProjects(projectRepository.count());

        return dto;

    }

}