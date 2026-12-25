package com.nikhil.member.service;

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nikhil.member.dto.MemberDto;
import com.nikhil.member.entity.Member;
import com.nikhil.member.repository.MemberRepository;
import com.nikhil.member.util.DateParser;
import com.nikhil.member.util.OptOutParser;

@Service
public class MemberService {

	private final MemberRepository memberRepository;

	public MemberService(MemberRepository memberRepository) {
		super();
		this.memberRepository = memberRepository;
	}

	@Transactional
	public Member merge(String tenantId, MemberDto dto, OffsetDateTime eventTime) {

		Member member = memberRepository.findByTenantIdAndMbrId(tenantId, dto.getMbrId())
				.orElseGet(() -> createNewMember(tenantId, dto));

		/*
		 * Ignore stale events. Merge is based on event time, not file/page order.
		 */
		if (member.getLastEventTime() != null && eventTime != null && !eventTime.isAfter(member.getLastEventTime())) {
			return member;
		}

		member.setFirstName(dto.getFirstName());
		member.setLastName(dto.getLastName());
		member.setSex(dto.getSex());
		member.setBirthYear(dto.getBirthYear());
		member.setPreferredLanguage(dto.getPreferredLanguage());
		member.setPhone(dto.getPhone());
		member.setCareManager(dto.getCareManager());
		member.setRiskLevel(dto.getRiskLevel());

		member.setOpenGaps(dto.getOpenGaps() == null ? new ArrayList<>() : new ArrayList<>(dto.getOpenGaps()));

		member.setLastContactAt(dto.getLastContactAt());
		member.setLastContactOutcome(dto.getLastContactOutcome());

		member.setOutreachOptOut(OptOutParser.parse(dto.getOutreachOptOut()));

		member.setDeceasedDate(DateParser.parse(dto.getDeceasedDate()));

		member.setLastEventTime(eventTime);

		return memberRepository.save(member);
	}

	private Member createNewMember(String tenantId, MemberDto dto) {
		Member member = new Member();

		member.setId(UUID.randomUUID().toString());
		member.setTenantId(tenantId);
		member.setMbrId(dto.getMbrId());

		return member;
	}

	public Member getMember(String tenantId, String mbrId) {

		return memberRepository.findByTenantIdAndMbrId(tenantId, mbrId)
				.orElseThrow(() -> new RuntimeException("MEMBER NOT FOUND WITH " + mbrId));
	}

	public List<Member> getCallList(String tenantId, String careManager) {
		if (careManager == null || careManager.isBlank()) {

			return memberRepository.findByTenantIdAndOutreachOptOutFalseAndDeceasedDateIsNull(tenantId);
		}

		return memberRepository.findByTenantIdAndCareManager(tenantId, careManager).stream()
				.filter(member -> !Boolean.TRUE.equals(member.getOutreachOptOut()))
				.filter(member -> member.getDeceasedDate() == null).toList();
	}

}
