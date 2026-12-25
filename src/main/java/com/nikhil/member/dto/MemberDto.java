package com.nikhil.member.dto;

import java.time.OffsetDateTime;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class MemberDto {

	@JsonProperty("mbr_id")
	private String mbrId;

	@JsonProperty("first_name")
	private String firstName;

	@JsonProperty("last_name")
	private String lastName;

	private String sex;

	@JsonProperty("birth_year")
	private Integer birthYear;

	@JsonProperty("preferred_language")
	private String preferredLanguage;

	private String phone;

	@JsonProperty("care_manager")
	private String careManager;

	@JsonProperty("risk_level")
	private String riskLevel;

	@JsonProperty("open_gaps")
	private List<String> openGaps;

	@JsonProperty("last_contact_at")
	private OffsetDateTime lastContactAt;

	@JsonProperty("last_contact_outcome")
	private String lastContactOutcome;

	@JsonProperty("outreach_opt_out")
	private String outreachOptOut;

	@JsonProperty("deceased_date")
	private String deceasedDate;

	// getters and setters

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

	public String getOutreachOptOut() {
		return outreachOptOut;
	}

	public void setOutreachOptOut(String outreachOptOut) {
		this.outreachOptOut = outreachOptOut;
	}

	public String getDeceasedDate() {
		return deceasedDate;
	}

	public void setDeceasedDate(String deceasedDate) {
		this.deceasedDate = deceasedDate;
	}
}