package com.nikhil.member.controller;

import com.nikhil.member.service.AdminService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/admin")
public class AdminController {

    private final AdminService adminService;

    public AdminController(AdminService adminService) {
        this.adminService = adminService;
    }

    @GetMapping("/stats")
    public ResponseEntity<Map<String, Object>> stats(
            @RequestHeader(
                    value = "X-Tenant-Id",
                    defaultValue = "lakeshore"
            ) String tenantId) {

        return ResponseEntity.ok(
                adminService.getStats(tenantId)
        );
    }
}