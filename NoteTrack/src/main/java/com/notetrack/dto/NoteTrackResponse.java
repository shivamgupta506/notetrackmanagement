package com.notetrack.dto;

import java.time.LocalDateTime;

public class NoteTrackResponse {

	private Long id;
	private String note;
	private String createdBy;
	private LocalDateTime createdAt;
	
	public NoteTrackResponse() {
		
	}
	
	public NoteTrackResponse(Long id, String note, String createdBy, LocalDateTime createdAt) {

		this.id = id;
		this.note = note;
		this.createdBy = createdBy;
		this.createdAt = createdAt;
	}	

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getNote() {
		return note;
	}

	public void setNote(String note) {
		this.note = note;
	}

	public String getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

}
