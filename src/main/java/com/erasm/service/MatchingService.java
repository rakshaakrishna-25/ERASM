package com.erasm.service;

import java.util.List;

import com.erasm.dto.EmployeeMatchDTO;

public interface MatchingService {

    List<EmployeeMatchDTO> findMatchingEmployees(Long requestId);

}