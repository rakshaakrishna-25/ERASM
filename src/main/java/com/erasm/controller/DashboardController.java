package com.erasm.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.erasm.dto.DashboardDTO;
import com.erasm.service.DashboardService;

@RestController
public class DashboardController {

    @Autowired
    private DashboardService dashboardService;

    @PreAuthorize("hasAnyAuthority('ADMIN','DELIVERY_MANAGER')")
    @GetMapping
    public DashboardDTO getDashboard(){

        return dashboardService.getDashboard();

    }

}