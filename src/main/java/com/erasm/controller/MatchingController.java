package com.erasm.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.erasm.dto.EmployeeMatchDTO;
import com.erasm.service.MatchingService;

@RestController
@RequestMapping("/api/matching")
public class MatchingController {

    @Autowired
    private MatchingService matchingService;

    @GetMapping("/{requestId}")
    public List<EmployeeMatchDTO> getMatchingEmployees(
            @PathVariable Long requestId){

        return matchingService
                .findMatchingEmployees(requestId);

    }

}