package com.erasm.service;

import java.util.List;

import com.erasm.dto.ProjectDTO;
import com.erasm.entity.Project;

public interface ProjectService {

    Project addProject(ProjectDTO dto);

    List<Project> getAllProjects();

    Project getProjectById(Long id);

    Project updateProject(Long id, ProjectDTO dto);

    void deleteProject(Long id);

}