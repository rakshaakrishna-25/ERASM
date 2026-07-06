package com.erasm.service;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import java.time.LocalDate;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.erasm.dto.ProjectDTO;
import com.erasm.entity.Project;
import com.erasm.repository.ProjectRepository;
import com.erasm.service.impl.ProjectServiceImpl;

@ExtendWith(MockitoExtension.class)
class ProjectServiceImplTest {

    @Mock
    ProjectRepository projectRepository;
    
    @Mock
    private AuditLogService auditLogService;

    @InjectMocks
    ProjectServiceImpl projectService;

    @Test
    void addProject_ShouldSaveProject() {

        ProjectDTO dto = new ProjectDTO();

        dto.setProjectCode("PR001");
        dto.setProjectName("ERASM");
        dto.setClientName("VVCE");
        dto.setDescription("Testing");
        dto.setStartDate(LocalDate.now());
        dto.setEndDate(LocalDate.now().plusDays(30));
        dto.setStatus("ACTIVE");

        when(projectRepository.findByProjectCode("PR001"))
                .thenReturn(Optional.empty());

        when(projectRepository.save(any(Project.class)))
                .thenAnswer(i -> i.getArgument(0));

        Project project = projectService.addProject(dto);

        assertNotNull(project);

    }

}