package com.erasm.service.impl;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.erasm.dto.ProjectDTO;
import com.erasm.entity.Project;
import com.erasm.repository.ProjectRepository;
import com.erasm.service.AuditLogService;
import com.erasm.service.ProjectService;

@Service
public class ProjectServiceImpl implements ProjectService {

    @Autowired
    private ProjectRepository projectRepository;
    
    @Autowired
    private AuditLogService auditLogService;
    
    private static final Logger logger =
            LoggerFactory.getLogger(ProjectServiceImpl.class);

    @Override
    public Project addProject(ProjectDTO dto) {

        if (projectRepository.findByProjectCode(dto.getProjectCode()).isPresent()) {
            throw new RuntimeException("Project Code Already Exists");
        }

        logger.info("Creating Project : {}", dto.getProjectCode());

        Project project = new Project();

        project.setProjectCode(dto.getProjectCode());
        project.setProjectName(dto.getProjectName());
        project.setClientName(dto.getClientName());
        project.setDescription(dto.getDescription());
        project.setStartDate(dto.getStartDate());
        project.setEndDate(dto.getEndDate());
        project.setStatus(dto.getStatus());

        Project savedProject = projectRepository.save(project);

        logger.info("Project Created Successfully : {}", savedProject.getProjectCode());

        auditLogService.logAction(
                "CREATE_PROJECT",
                "Admin",
                "Created Project " + savedProject.getProjectCode()
        );

        return savedProject;
    }
    @Override
    public List<Project> getAllProjects() {
        return projectRepository.findAll();
    }

    @Override
    public Project getProjectById(Long id) {
    	
    	

        return projectRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Project Not Found"));
    }

    @Override
    public Project updateProject(Long id, ProjectDTO dto) {
    	
    	

        Project project = projectRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Project Not Found"));

        project.setProjectCode(dto.getProjectCode());
        project.setProjectName(dto.getProjectName());
        project.setClientName(dto.getClientName());
        project.setDescription(dto.getDescription());
        project.setStartDate(dto.getStartDate());
        project.setEndDate(dto.getEndDate());
        project.setStatus(dto.getStatus());

        logger.info("Updating Project : {}", project.getProjectCode());

        Project updatedProject = projectRepository.save(project);

        logger.info("Project Updated Successfully : {}", updatedProject.getProjectCode());

        auditLogService.logAction(
                "UPDATE_PROJECT",
                "Admin",
                "Updated Project " + updatedProject.getProjectCode()
        );

        return updatedProject;
    }

    @Override
    public void deleteProject(Long id) {

        Project project = projectRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Project Not Found"));

        logger.warn("Deleting Project : {}", project.getProjectCode());

        projectRepository.delete(project);

        logger.info("Project Deleted Successfully");

        auditLogService.logAction(
                "DELETE_PROJECT",
                "Admin",
                "Deleted Project " + project.getProjectCode()
        );
    }
}