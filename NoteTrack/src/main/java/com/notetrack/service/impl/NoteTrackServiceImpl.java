package com.notetrack.service.impl;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.notetrack.dto.NoteTrackResponse;
import com.notetrack.entities.NoteTrackMst;
import com.notetrack.exception.BadRequestException;
import com.notetrack.repository.NoteTrackRepository;
import com.notetrack.service.NoteTrackService;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class NoteTrackServiceImpl implements NoteTrackService {

	private static final Logger log = LoggerFactory.getLogger(NoteTrackServiceImpl.class);
	
	@Autowired
	private NoteTrackRepository noteTrackRepository;

	@Override
	public List<NoteTrackResponse> listNotes(Long deviceId, Pageable pageable) {
		
		return noteTrackRepository.findByDeviceId(deviceId, pageable)
                .stream()
                .map(n -> new NoteTrackResponse(
                        n.getId(),
                        n.getNote(),
                        n.getCreatedBy(),
                        n.getCreatedAt()))
                .toList();
	}

	@Override
	public NoteTrackResponse createNote(Long deviceId, String note, String user) throws Exception {
		if (user == null || user.isBlank()) {
	            log.warn("Missing X-User header");
			throw new BadRequestException("X-User header is required");
		}

		if (note == null || note.isBlank()) {
	            log.warn("Blank note for device {}", deviceId);
			throw new BadRequestException("Note must not be blank");
		}

		if (note.length() > 1000) {
			throw new BadRequestException("Note must not exceed 1000 characters");
		}

		NoteTrackMst deviceNote = new NoteTrackMst();
		deviceNote.setDeviceId(deviceId);
		deviceNote.setNote(note);
		deviceNote.setCreatedBy(user);

		NoteTrackMst newDeviceNote = noteTrackRepository.save(deviceNote);
		NoteTrackResponse noteTrackResponse = new NoteTrackResponse();
		noteTrackResponse.setId(newDeviceNote.getId());
		noteTrackResponse.setNote(newDeviceNote.getNote());
		noteTrackResponse.setCreatedBy(newDeviceNote.getCreatedBy());
		noteTrackResponse.setCreatedAt(newDeviceNote.getCreatedAt());
		
		return noteTrackResponse;
	}

}
