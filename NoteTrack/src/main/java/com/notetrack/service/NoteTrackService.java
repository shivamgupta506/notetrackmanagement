package com.notetrack.service;

import java.util.List;

import org.springframework.data.domain.Pageable;

import com.notetrack.dto.NoteTrackResponse;

public interface NoteTrackService {

	public List<NoteTrackResponse> listNotes(Long deviceId, Pageable pageable);

	public NoteTrackResponse createNote(Long deviceId, String note, String user) throws Exception;
	
}
