package com.erasm.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.erasm.dto.ProjectDTO;
import com.erasm.entity.Project;
import com.erasm.service.ProjectService;

@RestController
@RequestMapping("/api/projects")
public class ProjectController {

    @Autowired
    private ProjectService projectService;

    @PreAuthorize("hasAnyAuthority('ADMIN','DELIVERY_MANAGER')")
    @PostMapping
    public Project addProject(@RequestBody ProjectDTO dto) {
        return projectService.addProject(dto);
    }

    @GetMapping
    public List<Project> getAllProjects() {
        return projectService.getAllProjects();
    }

    @GetMapping("/{id}")
    public Project getProjectById(@PathVariable Long id) {
        return projectService.getProjectById(id);
    }

    @PreAuthorize("hasAnyAuthority('ADMIN','DELIVERY_MANAGER')")
    @PutMapping("/{id}")
    public Project updateProject(@PathVariable Long id, 
                                 @RequestBody ProjectDTO dto) {
        return projectService.updateProject(id, dto);
    }

    @PreAuthorize("hasAuthority('ADMIN')")
    @DeleteMapping("/{id}")
    public String deleteProject(@PathVariable Long id) {
        projectService.deleteProject(id);
        return "Project Deleted Successfully";
    }
    
    
}