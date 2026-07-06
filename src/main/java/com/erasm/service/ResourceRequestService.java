package com.erasm.service;

import java.util.List;

import com.erasm.dto.ResourceRequestDTO;
import com.erasm.entity.ResourceRequest;

public interface ResourceRequestService {

    ResourceRequest createRequest(ResourceRequestDTO dto);

    List<ResourceRequest> getAllRequests();

    ResourceRequest getRequestById(Long id);

    ResourceRequest updateRequest(Long id,
                                  ResourceRequestDTO dto);

    void deleteRequest(Long id);
    
    ResourceRequest submitRequest(Long id);

    ResourceRequest approveRequest(Long id);

    ResourceRequest rejectRequest(Long id);

    ResourceRequest allocateRequest(Long id);

    ResourceRequest completeRequest(Long id);

}