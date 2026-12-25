package com.nikhil.member.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nikhil.member.entity.Claim;

public interface ClaimRepository extends JpaRepository<Claim, String> {

	boolean existsByTenantIdAndMbrIdAndCodeAndServiceDate(String tenantId, String mbrId, String code,
			LocalDate serviceDate);

	List<Claim> findByTenantIdAndMbrId(String tenantId, String mbrId);
	
	long countByTenantId(String tenantId);
}