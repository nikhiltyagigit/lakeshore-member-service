package com.nikhil.member.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.nikhil.member.dto.MemberDto;
import com.nikhil.member.entity.Member;
import com.nikhil.member.repository.MemberRepository;

class MemberServiceTest {

	private MemberRepository memberRepository;
	private MemberService memberService;

	@BeforeEach
	void setUp() {
		memberRepository = mock(MemberRepository.class);
		memberService = new MemberService(memberRepository);
	}

	@Test
	void shouldCreateMemberWhenMemberDoesNotExist() {

		MemberDto dto = createMemberDto();

		when(memberRepository.findByTenantIdAndMbrId("lakeshore", "SYN-M-311399")).thenReturn(Optional.empty());

		when(memberRepository.save(any(Member.class))).thenAnswer(invocation -> invocation.getArgument(0));

		OffsetDateTime eventTime = OffsetDateTime.parse("2026-12-12T00:00:00Z");

		Member result = memberService.merge("lakeshore", dto, eventTime);

		assertNotNull(result.getId());
		assertEquals("lakeshore", result.getTenantId());
		assertEquals("SYN-M-311399", result.getMbrId());
		assertEquals("Rosa", result.getFirstName());
		assertFalse(result.getOutreachOptOut());
		assertEquals(eventTime, result.getLastEventTime());

		verify(memberRepository).save(any(Member.class));
	}

	@Test
	void shouldIgnoreStaleEvent() {

		Member existing = createExistingMember(OffsetDateTime.parse("2026-12-12T00:00:00Z"));

		MemberDto dto = createMemberDto();

		when(memberRepository.findByTenantIdAndMbrId("lakeshore", "SYN-M-311399")).thenReturn(Optional.of(existing));

		OffsetDateTime staleEvent = OffsetDateTime.parse("2026-12-11T00:00:00Z");

		Member result = memberService.merge("lakeshore", dto, staleEvent);

		assertEquals("Rosa", result.getFirstName());
		assertEquals(OffsetDateTime.parse("2026-12-12T00:00:00Z"), result.getLastEventTime());

		verify(memberRepository, never()).save(any(Member.class));
	}

	@Test
	void shouldIgnoreDuplicateEventWithSameEventTime() {

		OffsetDateTime eventTime = OffsetDateTime.parse("2026-12-12T00:00:00Z");

		Member existing = createExistingMember(eventTime);

		MemberDto dto = createMemberDto();

		when(memberRepository.findByTenantIdAndMbrId("lakeshore", "SYN-M-311399")).thenReturn(Optional.of(existing));

		Member result = memberService.merge("lakeshore", dto, eventTime);

		assertSame(existing, result);

		verify(memberRepository, never()).save(any(Member.class));
	}

	@Test
	void shouldUpdateMemberWhenEventIsNewer() {

		Member existing = createExistingMember(OffsetDateTime.parse("2026-12-12T00:00:00Z"));

		MemberDto dto = createMemberDto();
		dto.setFirstName("Updated Rosa");

		when(memberRepository.findByTenantIdAndMbrId("lakeshore", "SYN-M-311399")).thenReturn(Optional.of(existing));

		when(memberRepository.save(any(Member.class))).thenAnswer(invocation -> invocation.getArgument(0));

		OffsetDateTime newerEvent = OffsetDateTime.parse("2026-12-13T00:00:00Z");

		Member result = memberService.merge("lakeshore", dto, newerEvent);

		assertEquals("Updated Rosa", result.getFirstName());
		assertEquals(newerEvent, result.getLastEventTime());

		verify(memberRepository).save(existing);
	}

	@Test
	void shouldExcludeOptedOutMembersFromCallList() {

		Member eligible = createExistingMember(OffsetDateTime.parse("2026-12-12T00:00:00Z"));

		Member optedOut = createExistingMember(OffsetDateTime.parse("2026-12-12T00:00:00Z"));

		optedOut.setMbrId("SYN-M-311400");
		optedOut.setOutreachOptOut(true);

		when(memberRepository.findByTenantIdAndOutreachOptOutFalseAndDeceasedDateIsNull("lakeshore"))
				.thenReturn(List.of(eligible));

		List<Member> result = memberService.getCallList("lakeshore", null);

		assertEquals(1, result.size());
		assertEquals("SYN-M-311399", result.get(0).getMbrId());
		assertFalse(result.get(0).getOutreachOptOut());

		verify(memberRepository).findByTenantIdAndOutreachOptOutFalseAndDeceasedDateIsNull("lakeshore");
	}

	private MemberDto createMemberDto() {

		MemberDto dto = new MemberDto();

		dto.setMbrId("SYN-M-311399");
		dto.setFirstName("Rosa");
		dto.setLastName("Ibarra");
		dto.setSex("M");
		dto.setBirthYear(1977);
		dto.setPreferredLanguage("es");
		dto.setPhone("(216) 555-0127");
		dto.setCareManager("Ito M.");
		dto.setRiskLevel("Moderate");
		dto.setOpenGaps(List.of("CBP"));
		dto.setLastContactOutcome("voicemail");
		dto.setOutreachOptOut("N");
		dto.setDeceasedDate(null);

		return dto;
	}

	private Member createExistingMember(OffsetDateTime eventTime) {

		Member member = new Member();

		member.setId("0e8589da-3aef-4af1-9e8e-1837435a0316");
		member.setTenantId("lakeshore");
		member.setMbrId("SYN-M-311399");
		member.setFirstName("Rosa");
		member.setLastName("Ibarra");
		member.setOutreachOptOut(false);
		member.setLastEventTime(eventTime);

		return member;
	}
}