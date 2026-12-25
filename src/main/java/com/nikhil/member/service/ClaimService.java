package com.nikhil.member.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nikhil.member.dto.ClaimDto;
import com.nikhil.member.entity.Claim;
import com.nikhil.member.repository.ClaimRepository;

@Service
public class ClaimService {

	private final ClaimRepository claimRepository;

	public ClaimService(ClaimRepository claimRepository) {
		this.claimRepository = claimRepository;
	}

	@Transactional
	public Claim saveIfNotExists(String tenantId, ClaimDto dto) {

		LocalDate serviceDate = LocalDate.parse(dto.getServiceDate());

		boolean exists = claimRepository.existsByTenantIdAndMbrIdAndCodeAndServiceDate(tenantId, dto.getMbrId(),
				dto.getCode(), serviceDate);

		if (exists) {
			return claimRepository.findByTenantIdAndMbrId(tenantId, dto.getMbrId()).stream().filter(
					claim -> claim.getCode().equals(dto.getCode()) && claim.getServiceDate().equals(serviceDate))
					.findFirst().orElseThrow();
		}

		Claim claim = new Claim();

		claim.setTenantId(tenantId);
		claim.setMbrId(dto.getMbrId());
		claim.setCode(dto.getCode());
		claim.setServiceDate(serviceDate);

		if (dto.getReceivedDate() != null && !dto.getReceivedDate().isBlank()) {
			claim.setReceivedDate(LocalDate.parse(dto.getReceivedDate()));
		}

		claim.setNote(dto.getNote());

		return claimRepository.save(claim);
	}

	public List<Claim> getClaims(String tenantId, String mbrId) {

		return claimRepository.findByTenantIdAndMbrId(tenantId, mbrId);
	}
}
