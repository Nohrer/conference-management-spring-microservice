package org.sid.conferenceservice.controller;

import org.sid.conferenceservice.dto.ConferenceRequestDTO;
import org.sid.conferenceservice.dto.ConferenceResponseDTO;
import org.sid.conferenceservice.entities.Conference;
import org.sid.conferenceservice.service.ConferenceService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/conferences")
public class ConferenceController {

    private final ConferenceService conferenceService;

    public ConferenceController(ConferenceService conferenceService) {
        this.conferenceService = conferenceService;
    }

    @PostMapping
    public ResponseEntity<Conference> createConference(@RequestBody ConferenceRequestDTO requestDTO) {
        Conference created = conferenceService.createConference(requestDTO);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    @GetMapping("/{id}/details")
    public ResponseEntity<ConferenceResponseDTO> getConferenceDetails(@PathVariable Long id) {
        ConferenceResponseDTO details = conferenceService.getConferenceDetails(id);
        return ResponseEntity.ok(details);
    }
}
