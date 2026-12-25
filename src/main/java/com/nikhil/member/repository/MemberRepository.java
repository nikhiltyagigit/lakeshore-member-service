package com.nikhil.member.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nikhil.member.entity.Member;

public interface MemberRepository extends JpaRepository<Member, String> {

	Optional<Member> findByTenantIdAndMbrId(String tenantId, String mbrId);

	List<Member> findByTenantIdAndCareManager(String tenantId, String careManager);

	List<Member> findByTenantIdAndOutreachOptOutFalseAndDeceasedDateIsNull(String tenantId);

	long countByTenantId(String tenantId);
}