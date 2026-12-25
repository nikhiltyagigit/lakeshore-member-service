package com.nikhil.member.entity;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(
    name = "members",
    uniqueConstraints = {
        @UniqueConstraint(
            name = "uk_member_tenant_mbr",
            columnNames = {"tenant_id", "mbr_id"}
        )
    }
)
public class Member {

    @Id
    private String id;

    @Column(name = "tenant_id", nullable = false)
    private String tenantId;

    @Column(name = "mbr_id", nullable = false)
    private String mbrId;

    @Column(name = "first_name")
    private String firstName;

    @Column(name = "last_name")
    private String lastName;

    private String sex;

    @Column(name = "birth_year")
    private Integer birthYear;

    @Column(name = "preferred_language")
    private String preferredLanguage;

    private String phone;

    @Column(name = "care_manager")
    private String careManager;

    @Column(name = "risk_level")
    private String riskLevel;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(
        name = "member_open_gaps",
        joinColumns = @JoinColumn(name = "member_id")
    )
    @Column(name = "gap_code")
    private List<String> openGaps = new ArrayList<>();

    @Column(name = "last_contact_at")
    private OffsetDateTime lastContactAt;

    @Column(name = "last_contact_outcome")
    private String lastContactOutcome;

    @Column(name = "outreach_opt_out")
    private Boolean outreachOptOut;

    @Column(name = "deceased_date")
    private LocalDate deceasedDate;

    @Column(name = "last_event_time")
    private OffsetDateTime lastEventTime;

    public Member() {
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTenantId() {
        return tenantId;
    }

    public void setTenantId(String tenantId) {
        this.tenantId = tenantId;
    }

    public String getMbrId() {
        return mbrId;
    }

    public void setMbrId(String mbrId) {
        this.mbrId = mbrId;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getSex() {
        return sex;
    }

    public void setSex(String sex) {
        this.sex = sex;
    }

    public Integer getBirthYear() {
        return birthYear;
    }

    public void setBirthYear(Integer birthYear) {
        this.birthYear = birthYear;
    }

    public String getPreferredLanguage() {
        return preferredLanguage;
    }

    public void setPreferredLanguage(String preferredLanguage) {
        this.preferredLanguage = preferredLanguage;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getCareManager() {
        return careManager;
    }

    public void setCareManager(String careManager) {
        this.careManager = careManager;
    }

    public String getRiskLevel() {
        return riskLevel;
    }

    public void setRiskLevel(String riskLevel) {
        this.riskLevel = riskLevel;
    }

    public List<String> getOpenGaps() {
        return openGaps;
    }

    public void setOpenGaps(List<String> openGaps) {
        this.openGaps = openGaps;
    }

    public OffsetDateTime getLastContactAt() {
        return lastContactAt;
    }

    public void setLastContactAt(OffsetDateTime lastContactAt) {
        this.lastContactAt = lastContactAt;
    }

    public String getLastContactOutcome() {
        return lastContactOutcome;
    }

    public void setLastContactOutcome(String lastContactOutcome) {
        this.lastContactOutcome = lastContactOutcome;
    }

    public Boolean getOutreachOptOut() {
        return outreachOptOut;
    }

    public void setOutreachOptOut(Boolean outreachOptOut) {
        this.outreachOptOut = outreachOptOut;
    }

    public LocalDate getDeceasedDate() {
        return deceasedDate;
    }

    public void setDeceasedDate(LocalDate deceasedDate) {
        this.deceasedDate = deceasedDate;
    }

    public OffsetDateTime getLastEventTime() {
        return lastEventTime;
    }

    public void setLastEventTime(OffsetDateTime lastEventTime) {
        this.lastEventTime = lastEventTime;
    }
}