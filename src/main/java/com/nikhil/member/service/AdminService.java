package com.nikhil.member.service;

import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.nikhil.member.repository.ClaimRepository;
import com.nikhil.member.repository.MemberRepository;
import com.nikhil.member.repository.OutcomeRepository;

@Service
public class AdminService {

	private final MemberRepository memberRepository;
	private final ClaimRepository claimRepository;
	private final OutcomeRepository outcomeRepository;

	public AdminService(MemberRepository memberRepository, ClaimRepository claimRepository,
			OutcomeRepository outcomeRepository) {

		this.memberRepository = memberRepository;
		this.claimRepository = claimRepository;
		this.outcomeRepository = outcomeRepository;
	}

	public Map<String, Object> getStats(String tenantId) {

		long totalMembers = memberRepository.countByTenantId(tenantId);

		long totalClaims = claimRepository.countByTenantId(tenantId);

		long totalOutcomes = outcomeRepository.countByTenantId(tenantId);

		long eligibleCallList = memberRepository.findByTenantIdAndOutreachOptOutFalseAndDeceasedDateIsNull(tenantId)
				.size();

		long optedOut = memberRepository.findAll().stream().filter(member -> tenantId.equals(member.getTenantId()))
				.filter(member -> Boolean.TRUE.equals(member.getOutreachOptOut())).count();

		long deceased = memberRepository.findAll().stream().filter(member -> tenantId.equals(member.getTenantId()))
				.filter(member -> member.getDeceasedDate() != null).count();

		Map<String, Object> stats = new LinkedHashMap<>();

		stats.put("tenantId", tenantId);
		stats.put("totalMembers", totalMembers);
		stats.put("totalClaims", totalClaims);
		stats.put("totalOutcomes", totalOutcomes);
		stats.put("eligibleCallList", eligibleCallList);
		stats.put("optedOut", optedOut);
		stats.put("deceased", deceased);

		return stats;
	}
}