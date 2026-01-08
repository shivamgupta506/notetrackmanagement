package com.notetrack.repository;

import java.util.List;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.notetrack.entities.NoteTrackMst;

public interface NoteTrackRepository extends JpaRepository<NoteTrackMst, Long> {

	@Query(" SELECT dn FROM NoteTrackMst dn WHERE dn.deviceId = :deviceId ORDER BY dn.createdAt DESC ")
	public List<NoteTrackMst> findByDeviceId(@Param("deviceId") Long deviceId, Pageable pageable);

}
