package com.nikhil.member.controller;

import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nikhil.member.service.ClaimIngestionService;
import com.nikhil.member.service.IngestionService;

@RestController
@RequestMapping("/api/v1/ingest")
public class IngestionController {

	private final IngestionService ingestionService;
	private final ClaimIngestionService claimIngestionService;

	public IngestionController(IngestionService ingestionService, ClaimIngestionService claimIngestionService) {

		this.ingestionService = ingestionService;
		this.claimIngestionService = claimIngestionService;
	}

	@PostMapping("/members")
	public ResponseEntity<Map<String, Object>> ingestMembers(
			@RequestHeader(value = "X-Tenant-Id", defaultValue = "lakeshore") String tenantId) {

		int processed = ingestionService.ingestMembers(tenantId);

		return ResponseEntity.ok(Map.of("status", "completed", "tenantId", tenantId, "processed", processed));
	}
	
	@PostMapping("/claims")
	public ResponseEntity<Map<String, Object>> ingestClaims(
	        @RequestHeader(
	                value = "X-Tenant-Id",
	                defaultValue = "lakeshore"
	        ) String tenantId) {

	    int processed =
	            claimIngestionService.ingestClaims(tenantId);

	    return ResponseEntity.ok(
	            Map.of(
	                    "status", "completed",
	                    "tenantId", tenantId,
	                    "processed", processed
	            )
	    );
	}
}