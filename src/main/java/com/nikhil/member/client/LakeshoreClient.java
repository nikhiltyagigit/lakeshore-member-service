package com.nikhil.member.client;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;

import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;

import com.nikhil.member.dto.ClaimDto;
import com.nikhil.member.dto.MemberPageDto;

import tools.jackson.databind.ObjectMapper;

@Component
public class LakeshoreClient {

	private final ObjectMapper objectMapper;

	public LakeshoreClient(ObjectMapper objectMapper) {
		this.objectMapper = objectMapper;
	}

	public MemberPageDto getMembers(int page) {

		try {
			ClassPathResource resource = new ClassPathResource("fixtures/members/page_" + page + ".json");

			return objectMapper.readValue(resource.getInputStream(), MemberPageDto.class);

		} catch (IOException e) {
			throw new RuntimeException("Failed to read member fixture page " + page, e);
		}
	}

	public List<ClaimDto> getRecentClaims() {

		try {
			ClassPathResource resource = new ClassPathResource("fixtures/claims/recent_claims.json");

			ClaimDto[] claims = objectMapper.readValue(resource.getInputStream(), ClaimDto[].class);

			return Arrays.asList(claims);

		} catch (IOException e) {
			throw new RuntimeException("Failed to read recent claims fixture", e);
		}
	}
}