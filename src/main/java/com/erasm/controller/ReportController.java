package com.erasm.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.erasm.dto.ReportDTO;
import com.erasm.service.ReportService;

@RestController
@RequestMapping("/api/reports")
public class ReportController {

    @Autowired
    private ReportService reportService;

    @PreAuthorize("hasAnyAuthority('ADMIN','DELIVERY_MANAGER')")
    @GetMapping("/skill/{skillName}")
    public List<ReportDTO> getEmployeesBySkill(
            @PathVariable String skillName){

        return reportService
                .getEmployeesBySkill(skillName);

    }

}