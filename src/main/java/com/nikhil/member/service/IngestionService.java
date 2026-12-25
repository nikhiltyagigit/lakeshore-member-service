package com.nikhil.member.service;

import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;

import org.springframework.stereotype.Service;

import com.nikhil.member.client.LakeshoreClient;
import com.nikhil.member.dto.MemberDto;
import com.nikhil.member.dto.MemberPageDto;

@Service
public class IngestionService {

	private final LakeshoreClient lakeshoreClient;
	private final MemberService memberMergeService;

	public IngestionService(LakeshoreClient lakeshoreClient, MemberService memberMergeService) {

		this.lakeshoreClient = lakeshoreClient;
		this.memberMergeService = memberMergeService;
	}

	public int ingestMembers(String tenantId) {

		int page = 1;
		int processed = 0;

		while (true) {

			MemberPageDto response = lakeshoreClient.getMembers(page);

			if (response == null || response.getData() == null) {
				break;
			}

			OffsetDateTime eventTime = LocalDate.parse(response.getSnapshotDate()).atStartOfDay(ZoneOffset.UTC)
					.toOffsetDateTime();

			for (MemberDto memberDto : response.getData()) {

				memberMergeService.merge(tenantId, memberDto, eventTime);

				processed++;
			}

			String nextPage = response.getNextPage();

			if (nextPage == null || nextPage.isBlank()) {
				break;
			}

			page = Integer.parseInt(nextPage.substring(nextPage.indexOf("page=") + 5));
		}

		return processed;
	}
}