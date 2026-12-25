package com.nikhil.member.service;

import com.nikhil.member.dto.OutcomeDto;
import com.nikhil.member.entity.Outcome;
import com.nikhil.member.repository.OutcomeRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.OffsetDateTime;
import java.util.List;

@Service
public class OutcomeService {

    private final OutcomeRepository outcomeRepository;

    public OutcomeService(OutcomeRepository outcomeRepository) {
        this.outcomeRepository = outcomeRepository;
    }

    @Transactional
    public Outcome createOutcome(
            String tenantId,
            OutcomeDto dto) {

        OffsetDateTime occurredAt = OffsetDateTime.now();

        Outcome outcome = new Outcome();

        outcome.setTenantId(tenantId);
        outcome.setMbrId(dto.getMbrId());
        outcome.setOutcome(dto.getOutcome());
        outcome.setNotes(dto.getNotes());
        outcome.setOccurredAt(occurredAt);

        return outcomeRepository.save(outcome);
    }

    public List<Outcome> getOutcomes(
            String tenantId,
            String mbrId) {

        return outcomeRepository
                .findByTenantIdAndMbrIdOrderByOccurredAtDesc(
                        tenantId,
                        mbrId
                );
    }
}