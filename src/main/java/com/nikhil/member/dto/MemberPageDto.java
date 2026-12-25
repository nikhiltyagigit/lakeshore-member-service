package com.nikhil.member.dto;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class MemberPageDto {

	@JsonProperty("snapshot_date")
	private String snapshotDate;
	private Integer page;

	@JsonProperty("page_size")
	private Integer pageSize;

	@JsonProperty("total_pages")
	private Integer totalPages;

	@JsonProperty("next_page")
	private String nextPage;

	private List<MemberDto> data;

	public String getSnapshotDate() {
		return snapshotDate;
	}

	public void setSnapshotDate(String snapshotDate) {
		this.snapshotDate = snapshotDate;
	}

	public Integer getPage() {
		return page;
	}

	public void setPage(Integer page) {
		this.page = page;
	}

	public Integer getPageSize() {
		return pageSize;
	}

	public void setPageSize(Integer pageSize) {
		this.pageSize = pageSize;
	}

	public Integer getTotalPages() {
		return totalPages;
	}

	public void setTotalPages(Integer totalPages) {
		this.totalPages = totalPages;
	}

	public String getNextPage() {
		return nextPage;
	}

	public void setNextPage(String nextPage) {
		this.nextPage = nextPage;
	}

	public List<MemberDto> getData() {
		return data;
	}

	public void setData(List<MemberDto> data) {
		this.data = data;
	}
}