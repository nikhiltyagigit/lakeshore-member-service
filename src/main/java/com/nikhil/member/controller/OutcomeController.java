package com.nikhil.member.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nikhil.member.dto.OutcomeDto;
import com.nikhil.member.entity.Outcome;
import com.nikhil.member.service.OutcomeService;

@RestController
@RequestMapping("/api/v1/outcomes")
public class OutcomeController {

	private final OutcomeService outcomeService;

	public OutcomeController(OutcomeService outcomeService) {
		this.outcomeService = outcomeService;
	}

	@PostMapping
	public ResponseEntity<Outcome> createOutcome(
			@RequestHeader(value = "X-Tenant-Id", defaultValue = "lakeshore") String tenantId,
			@RequestBody OutcomeDto dto) {

		return ResponseEntity.ok(outcomeService.createOutcome(tenantId, dto));
	}

	@GetMapping("/{mbrId}")
	public ResponseEntity<List<Outcome>> getOutcomes(
			@RequestHeader(value = "X-Tenant-Id", defaultValue = "lakeshore") String tenantId,
			@PathVariable String mbrId) {

		return ResponseEntity.ok(outcomeService.getOutcomes(tenantId, mbrId));
	}
}