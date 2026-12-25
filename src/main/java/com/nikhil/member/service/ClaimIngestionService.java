package com.nikhil.member.service;

import com.nikhil.member.client.LakeshoreClient;
import com.nikhil.member.dto.ClaimDto;
import org.springframework.stereotype.Service;

@Service
public class ClaimIngestionService {

    private final LakeshoreClient lakeshoreClient;
    private final ClaimService claimService;

    public ClaimIngestionService(
            LakeshoreClient lakeshoreClient,
            ClaimService claimService) {
        this.lakeshoreClient = lakeshoreClient;
        this.claimService = claimService;
    }

    public int ingestClaims(String tenantId) {

        int processed = 0;

        for (ClaimDto claimDto :
                lakeshoreClient.getRecentClaims()) {

            claimService.saveIfNotExists(
                    tenantId,
                    claimDto
            );

            processed++;
        }

        return processed;
    }
}
