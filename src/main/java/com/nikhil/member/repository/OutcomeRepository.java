package com.nikhil.member.repository;

import com.nikhil.member.entity.Outcome;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.Optional;

public interface OutcomeRepository extends JpaRepository<Outcome, String> {

    Optional<Outcome> findByTenantIdAndMbrIdAndOccurredAt(
            String tenantId,
            String mbrId,
            OffsetDateTime occurredAt
    );

    List<Outcome> findByTenantIdAndMbrIdOrderByOccurredAtDesc(
            String tenantId,
            String mbrId
    );
    
    long countByTenantId(String tenantId);
}