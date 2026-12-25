package com.nikhil.member.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public class OutcomeDto {

    @JsonProperty("mbr_id")
    private String mbrId;

    private String outcome;

    private String notes;

    public String getMbrId() {
        return mbrId;
    }

    public void setMbrId(String mbrId) {
        this.mbrId = mbrId;
    }

    public String getOutcome() {
        return outcome;
    }

    public void setOutcome(String outcome) {
        this.outcome = outcome;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }
}