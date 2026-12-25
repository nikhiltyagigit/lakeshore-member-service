package com.nikhil.member.controller;

import com.nikhil.member.entity.Claim;
import com.nikhil.member.service.ClaimService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/claims")
public class ClaimController {

    private final ClaimService claimService;

    public ClaimController(ClaimService claimService) {
        this.claimService = claimService;
    }

    @GetMapping("/{mbrId}")
    public ResponseEntity<List<Claim>> getClaims(
            @RequestHeader(
                    value = "X-Tenant-Id",
                    defaultValue = "lakeshore"
            ) String tenantId,
            @PathVariable String mbrId) {

        return ResponseEntity.ok(
                claimService.getClaims(
                        tenantId,
                        mbrId
                )
        );
    }
}