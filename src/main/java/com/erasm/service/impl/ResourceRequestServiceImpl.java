package com.erasm.service.impl;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.erasm.dto.ResourceRequestDTO;
import com.erasm.entity.Project;
import com.erasm.entity.ResourceRequest;
import com.erasm.entity.Skill;
import com.erasm.enums.RequestStatus;
import com.erasm.repository.ProjectRepository;
import com.erasm.repository.ResourceRequestRepository;
import com.erasm.repository.SkillRepository;
import com.erasm.service.AuditLogService;
import com.erasm.service.ResourceRequestService;

@Service
public class ResourceRequestServiceImpl
implements ResourceRequestService{

    @Autowired
    private ResourceRequestRepository requestRepository;

    @Autowired
    private ProjectRepository projectRepository;

    @Autowired
    private SkillRepository skillRepository;
    
    @Autowired
    private AuditLogService auditLogService;
    
    private static final Logger logger =
            LoggerFactory.getLogger(ResourceRequestServiceImpl.class);

    @Override
    public ResourceRequest createRequest(ResourceRequestDTO dto) {

        Project project = projectRepository.findById(dto.getProjectId())
                .orElseThrow(() -> new RuntimeException("Project Not Found"));

        Skill skill = skillRepository.findById(dto.getSkillId())
                .orElseThrow(() -> new RuntimeException("Skill Not Found"));
        
        logger.info("Creating Resource Request");

        ResourceRequest request = new ResourceRequest();

        request.setProject(project);
        request.setSkill(skill);
        request.setRequiredEmployees(dto.getRequiredEmployees());
        request.setMinimumExperience(dto.getMinimumExperience());
        request.setRequestStatus(dto.getRequestStatus());

        ResourceRequest savedRequest =
                requestRepository.save(request);
        
        logger.info("Resource Request Created Successfully : {}", savedRequest.getRequestId());


        auditLogService.logAction(
                "CREATE_RESOURCE_REQUEST",
                "Manager",
                "Created Request " + savedRequest.getRequestId()
        );

        return savedRequest;

    }

    @Override
    public List<ResourceRequest> getAllRequests() {

        return requestRepository.findAll();

    }

    @Override
    public ResourceRequest getRequestById(Long id) {

        return requestRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Request Not Found"));

    }

    @Override
    public ResourceRequest updateRequest(Long id,
                                         ResourceRequestDTO dto) {

        ResourceRequest request = requestRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Request Not Found"));

        request.setRequiredEmployees(dto.getRequiredEmployees());
        request.setMinimumExperience(dto.getMinimumExperience());
        request.setRequestStatus(dto.getRequestStatus());

        logger.info("Updating Resource Request : {}", request.getRequestId());

        ResourceRequest updatedRequest = requestRepository.save(request);

        logger.info("Resource Request Updated Successfully");

        auditLogService.logAction(
                "UPDATE_RESOURCE_REQUEST",
                "Admin",
                "Updated Resource Request " + updatedRequest.getRequestId()
        );

        return updatedRequest;

    }

    @Override
    public void deleteRequest(Long id) {

        ResourceRequest request = requestRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Request Not Found"));

        logger.warn("Deleting Resource Request : {}", request.getRequestId());
        requestRepository.delete(request);
        
        logger.info("Resource Request Deleted Successfully");

        auditLogService.logAction(
                "DELETE_RESOURCE_REQUEST",
                "Admin",
                "Deleted Resource Request " + request.getRequestId()
        );

    }
    
    @Override
    public ResourceRequest submitRequest(Long id) {

        ResourceRequest request = requestRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Request Not Found"));

        request.setRequestStatus(RequestStatus.SUBMITTED);

        return requestRepository.save(request);

    }
    @Override
    public ResourceRequest approveRequest(Long id) {

        ResourceRequest request = requestRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Request Not Found"));
        auditLogService.logAction(
                "APPROVE_REQUEST",
                "Manager",
                "Approved Request " + request.getRequestId()
        );

        request.setRequestStatus(RequestStatus.APPROVED);
        return requestRepository.save(request);

        
    }
    @Override
    public ResourceRequest rejectRequest(Long id) {
  
        ResourceRequest request = requestRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Request Not Found"));
        
        auditLogService.logAction(
                "APPROVE_REQUEST",
                "Manager",
                "Approved Request " + request.getRequestId()
        );

        request.setRequestStatus(RequestStatus.REJECTED);
        return requestRepository.save(request);

       

    }
    @Override
    public ResourceRequest allocateRequest(Long id) {

        ResourceRequest request = requestRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Request Not Found"));

        request.setRequestStatus(RequestStatus.ALLOCATED);
        
        auditLogService.logAction(
                "APPROVE_REQUEST",
                "Manager",
                "Approved Request " + request.getRequestId()
        );

        return requestRepository.save(request);
        

    }
    @Override
    public ResourceRequest completeRequest(Long id) {

        ResourceRequest request = requestRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Request Not Found"));

        request.setRequestStatus(RequestStatus.COMPLETED);
        auditLogService.logAction(
                "APPROVE_REQUEST",
                "Manager",
                "Approved Request " + request.getRequestId()
        );

        return requestRepository.save(request);

    }

}