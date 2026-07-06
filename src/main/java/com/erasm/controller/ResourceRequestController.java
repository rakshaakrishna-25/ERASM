package com.erasm.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.erasm.dto.ResourceRequestDTO;
import com.erasm.entity.ResourceRequest;
import com.erasm.service.ResourceRequestService;

@RestController
@RequestMapping("/api/resource-requests")
public class ResourceRequestController {

    @Autowired
    private ResourceRequestService resourceRequestService;

    @PreAuthorize("hasAnyAuthority('ADMIN','DELIVERY_MANAGER')")
    @PostMapping
    public ResourceRequest createRequest(
            @RequestBody ResourceRequestDTO dto){

        return resourceRequestService.createRequest(dto);

    }

    @GetMapping
    public List<ResourceRequest> getAllRequests(){

        return resourceRequestService.getAllRequests();

    }

    @GetMapping("/{id}")
    public ResourceRequest getRequestById(
            @PathVariable Long id){

        return resourceRequestService.getRequestById(id);

    }

    @PreAuthorize("hasAnyAuthority('ADMIN','DELIVERY_MANAGER')")
    @PutMapping("/{id}")
    public ResourceRequest updateRequest(
            @PathVariable Long id,
            @RequestBody ResourceRequestDTO dto){

        return resourceRequestService.updateRequest(id, dto);

    }

    @PreAuthorize("hasAuthority('ADMIN')")
    @DeleteMapping("/{id}")
    public String deleteRequest(
            @PathVariable Long id){

        resourceRequestService.deleteRequest(id);

        return "Request Deleted Successfully";

    }
    
    @PutMapping("/{id}/submit")
    public ResourceRequest submitRequest(@PathVariable Long id){

        return resourceRequestService.submitRequest(id);

    }
    
    @PutMapping("/{id}/approve")
    public ResourceRequest approveRequest(@PathVariable Long id){

        return resourceRequestService.approveRequest(id);

    }
    
    @PutMapping("/{id}/reject")
    public ResourceRequest rejectRequest(@PathVariable Long id){

        return resourceRequestService.rejectRequest(id);

    }
    
    @PutMapping("/{id}/allocate")
    public ResourceRequest allocateRequest(@PathVariable Long id){

        return resourceRequestService.allocateRequest(id);

    }
    
    @PutMapping("/{id}/complete")
    public ResourceRequest completeRequest(@PathVariable Long id){

        return resourceRequestService.completeRequest(id);

    }
    
    

}