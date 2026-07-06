package com.erasm.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.erasm.dto.ResourceRequestDTO;
import com.erasm.entity.Project;
import com.erasm.entity.ResourceRequest;
import com.erasm.entity.Skill;
import com.erasm.enums.RequestStatus;
import com.erasm.repository.ProjectRepository;
import com.erasm.repository.ResourceRequestRepository;
import com.erasm.repository.SkillRepository;
import com.erasm.service.impl.ResourceRequestServiceImpl;

@ExtendWith(MockitoExtension.class)
class ResourceRequestServiceImplTest {

    @Mock
    private ResourceRequestRepository requestRepository;

    @Mock
    private ProjectRepository projectRepository;

    @Mock
    private SkillRepository skillRepository;

    @Mock
    private AuditLogService auditLogService;

    @InjectMocks
    private ResourceRequestServiceImpl resourceRequestService;

    @Test
    void createRequest_ShouldSaveRequest() {

        Project project = new Project();
        project.setProjectId(1L);

        Skill skill = new Skill();
        skill.setSkillId(1L);

        ResourceRequestDTO dto = new ResourceRequestDTO();

        dto.setProjectId(1L);
        dto.setSkillId(1L);
        dto.setRequiredEmployees(5);
        dto.setMinimumExperience(2.0);
        dto.setRequestStatus(RequestStatus.SUBMITTED);

        when(projectRepository.findById(1L))
                .thenReturn(Optional.of(project));

        when(skillRepository.findById(1L))
                .thenReturn(Optional.of(skill));

        when(requestRepository.save(any(ResourceRequest.class)))
                .thenAnswer(i -> i.getArgument(0));

        ResourceRequest request =
                resourceRequestService.createRequest(dto);

        assertNotNull(request);

        assertEquals(5,
                request.getRequiredEmployees());

        verify(requestRepository)
                .save(any(ResourceRequest.class));
    }

    @Test
    void approveRequest_ShouldApproveRequest() {

        ResourceRequest request = new ResourceRequest();

        request.setRequestId(1L);

        when(requestRepository.findById(1L))
                .thenReturn(Optional.of(request));

        when(requestRepository.save(any(ResourceRequest.class)))
                .thenAnswer(i -> i.getArgument(0));

        ResourceRequest approved =
                resourceRequestService.approveRequest(1L);

        assertEquals(RequestStatus.APPROVED,
                approved.getRequestStatus());
    }

    @Test
    void rejectRequest_ShouldRejectRequest() {

        ResourceRequest request = new ResourceRequest();

        request.setRequestId(1L);

        when(requestRepository.findById(1L))
                .thenReturn(Optional.of(request));

        when(requestRepository.save(any(ResourceRequest.class)))
                .thenAnswer(i -> i.getArgument(0));

        ResourceRequest rejected =
                resourceRequestService.rejectRequest(1L);

        assertEquals(RequestStatus.REJECTED,
                rejected.getRequestStatus());
    }

    @Test
    void deleteRequest_ShouldDeleteRequest() {

        ResourceRequest request = new ResourceRequest();

        request.setRequestId(1L);

        when(requestRepository.findById(1L))
                .thenReturn(Optional.of(request));

        resourceRequestService.deleteRequest(1L);

        verify(requestRepository)
                .delete(request);
    }

}