package com.nikhil.member.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public class ClaimDto {

	@JsonProperty("mbr_id")
	private String mbrId;

	private String code;

	@JsonProperty("service_date")
	private String serviceDate;

	@JsonProperty("received_date")
	private String receivedDate;

	private String note;

	public String getMbrId() {
		return mbrId;
	}

	public void setMbrId(String mbrId) {
		this.mbrId = mbrId;
	}

	public String getCode() {
		return code;
	}

	public void setCode(String code) {
		this.code = code;
	}

	public String getServiceDate() {
		return serviceDate;
	}

	public void setServiceDate(String serviceDate) {
		this.serviceDate = serviceDate;
	}

	public String getReceivedDate() {
		return receivedDate;
	}

	public void setReceivedDate(String receivedDate) {
		this.receivedDate = receivedDate;
	}

	public String getNote() {
		return note;
	}

	public void setNote(String note) {
		this.note = note;
	}
}
