package com.nikhil.member.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.nikhil.member.entity.Member;
import com.nikhil.member.service.MemberService;

@RestController
@RequestMapping("/api/v1/members")
public class MemberController {

	private final MemberService memberService;

	public MemberController(MemberService memberService) {
		this.memberService = memberService;
	}

	@GetMapping("/{mbrId}")
	public ResponseEntity<Member> getMember(
			@RequestHeader(value = "X-Tenant-Id", defaultValue = "lakeshore") String tenantId,
			@PathVariable String mbrId) {

		return ResponseEntity.ok(memberService.getMember(tenantId, mbrId));
	}

	@GetMapping("/call-list")
	public ResponseEntity<List<Member>> getCallList(
			@RequestHeader(value = "X-Tenant-Id", defaultValue = "lakeshore") String tenantId,
			@RequestParam(required = false) String careManager) {

		return ResponseEntity.ok(memberService.getCallList(tenantId, careManager));
	}

	// GET http://localhost:8080/api/v1/members/{mbrId}
	// X-Tenant-Id: lakeshore

	//	GET http://localhost:8080/api/v1/members/call-list
	//	X-Tenant-Id: lakeshore
	
	//	GET http://localhost:8080/api/v1/members/call-list?careManager=John
	//	X-Tenant-Id: lakeshore


}