package com.notetrack.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.notetrack.dto.NoteTrackRequest;
import com.notetrack.dto.NoteTrackResponse;
import com.notetrack.service.NoteTrackService;

import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/api/v1/devices/")
@Slf4j
public class NoteTrackController {

	private static final Logger log = LoggerFactory.getLogger(NoteTrackController.class);

	@Autowired
	private NoteTrackService noteTrackService;

	@PostMapping("{deviceId}/notes")
	public ResponseEntity<NoteTrackResponse> createNote(@PathVariable Long deviceId,
			@RequestHeader(value = "X-User", required = false) String user, @RequestBody NoteTrackRequest request)
			throws Exception {
		log.info("Create note request for deviceId={}, user={}", deviceId, user);
		return ResponseEntity.ok(noteTrackService.createNote(deviceId, request.getNote(), user));
	}

	@GetMapping("{deviceId}/notes")
	public ResponseEntity<List<NoteTrackResponse>> listNotes(@PathVariable Long deviceId,
			@RequestParam(defaultValue = "0") Integer page, @RequestParam(defaultValue = "20") Integer limit) {
		
		log.info("List notes request for deviceId={}", deviceId);
		
		Pageable pageable = PageRequest.of(page, limit);
		return ResponseEntity.ok(noteTrackService.listNotes(deviceId, pageable));
	}

}
