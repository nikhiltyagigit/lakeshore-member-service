package com.nikhil.member.entity;

import jakarta.persistence.*;

import java.time.OffsetDateTime;
import java.util.UUID;

@Entity
@Table(
        name = "outcomes",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "uk_outcome_tenant_member_time",
                        columnNames = {
                                "tenant_id",
                                "mbr_id",
                                "occurred_at"
                        }
                )
        }
)
public class Outcome {

    @Id
    private String id;

    @Column(name = "tenant_id", nullable = false)
    private String tenantId;

    @Column(name = "mbr_id", nullable = false)
    private String mbrId;

    @Column(nullable = false)
    private String outcome;

    private String notes;

    @Column(name = "occurred_at", nullable = false)
    private OffsetDateTime occurredAt;

    public Outcome() {
        this.id = UUID.randomUUID().toString();
    }

    public String getId() {
        return id;
    }

    public String getTenantId() {
        return tenantId;
    }

    public String getMbrId() {
        return mbrId;
    }

    public String getOutcome() {
        return outcome;
    }

    public String getNotes() {
        return notes;
    }

    public OffsetDateTime getOccurredAt() {
        return occurredAt;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setTenantId(String tenantId) {
        this.tenantId = tenantId;
    }

    public void setMbrId(String mbrId) {
        this.mbrId = mbrId;
    }

    public void setOutcome(String outcome) {
        this.outcome = outcome;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public void setOccurredAt(OffsetDateTime occurredAt) {
        this.occurredAt = occurredAt;
    }
}