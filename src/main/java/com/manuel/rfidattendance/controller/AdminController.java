package com.manuel.rfidattendance.controller;

import com.manuel.rfidattendance.response.DashboardResponse;
import com.manuel.rfidattendance.service.AdminService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
public class AdminController {
    private final AdminService adminService;

    @GetMapping("/dashboard")
    public DashboardResponse getDashboardMetrics() {
        return adminService.getDashboardMetrics();
    }
}
