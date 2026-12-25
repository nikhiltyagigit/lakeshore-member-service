package com.nikhil.member.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import java.time.LocalDate;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.nikhil.member.dto.ClaimDto;
import com.nikhil.member.entity.Claim;
import com.nikhil.member.repository.ClaimRepository;

class ClaimServiceTest {

	private ClaimRepository claimRepository;
	private ClaimService claimService;

	@BeforeEach
	void setUp() {
		claimRepository = mock(ClaimRepository.class);
		claimService = new ClaimService(claimRepository);
	}

	@Test
	void shouldCreateClaimWhenClaimDoesNotExist() {

		ClaimDto dto = createClaimDto();

		when(claimRepository.existsByTenantIdAndMbrIdAndCodeAndServiceDate("lakeshore", "SYN-M-311399", "99213",
				LocalDate.of(2026, 12, 1))).thenReturn(false);

		when(claimRepository.save(any(Claim.class))).thenAnswer(invocation -> invocation.getArgument(0));

		Claim result = claimService.saveIfNotExists("lakeshore", dto);

		assertEquals("lakeshore", result.getTenantId());
		assertEquals("SYN-M-311399", result.getMbrId());
		assertEquals("99213", result.getCode());
		assertEquals(LocalDate.of(2026, 12, 1), result.getServiceDate());

		verify(claimRepository).save(any(Claim.class));
	}

	@Test
	void shouldNotCreateDuplicateClaim() {

		ClaimDto dto = createClaimDto();

		when(claimRepository.existsByTenantIdAndMbrIdAndCodeAndServiceDate("lakeshore", "SYN-M-311399", "99213",
				LocalDate.of(2026, 12, 1))).thenReturn(true);

		Claim existing = new Claim();
		existing.setTenantId("lakeshore");
		existing.setMbrId("SYN-M-311399");
		existing.setCode("99213");
		existing.setServiceDate(LocalDate.of(2026, 12, 1));

		when(claimRepository.findByTenantIdAndMbrId("lakeshore", "SYN-M-311399")).thenReturn(List.of(existing));

		Claim result = claimService.saveIfNotExists("lakeshore", dto);

		assertSame(existing, result);

		verify(claimRepository, never()).save(any(Claim.class));
	}

	private ClaimDto createClaimDto() {

		ClaimDto dto = new ClaimDto();

		dto.setMbrId("SYN-M-311399");
		dto.setCode("99213");
		dto.setServiceDate("2026-12-01");
		dto.setReceivedDate("2026-12-03");
		dto.setNote("Office visit");

		return dto;
	}
}