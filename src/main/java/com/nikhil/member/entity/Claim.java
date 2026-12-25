package com.nikhil.member.entity;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

@Entity
@Table(name = "claims", uniqueConstraints = {
		@UniqueConstraint(name = "uk_claim_tenant_member_code_date", columnNames = { "tenant_id", "mbr_id", "code",
				"service_date" }) })
public class Claim {

	@Id
	@GeneratedValue(strategy = GenerationType.UUID)
	private String id;

	@Column(name = "tenant_id", nullable = false)
	private String tenantId;

	@Column(name = "mbr_id", nullable = false)
	private String mbrId;

	@Column(nullable = false)
	private String code;

	@Column(name = "service_date", nullable = false)
	private LocalDate serviceDate;

	@Column(name = "received_date")
	private LocalDate receivedDate;

	@Column(columnDefinition = "TEXT")
	private String note;

	public Claim() {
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

	public String getCode() {
		return code;
	}

	public LocalDate getServiceDate() {
		return serviceDate;
	}

	public LocalDate getReceivedDate() {
		return receivedDate;
	}

	public String getNote() {
		return note;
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

	public void setCode(String code) {
		this.code = code;
	}

	public void setServiceDate(LocalDate serviceDate) {
		this.serviceDate = serviceDate;
	}

	public void setReceivedDate(LocalDate receivedDate) {
		this.receivedDate = receivedDate;
	}

	public void setNote(String note) {
		this.note = note;
	}
}