package org.sid.keynoteservice.controller;

import org.sid.keynoteservice.dto.KeynoteDTO;
import org.sid.keynoteservice.service.KeynoteService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/keynotes")
public class KeynoteController {
    private final KeynoteService keynoteService;
    public KeynoteController(KeynoteService keynoteService) {
        this.keynoteService = keynoteService;
    }

    @GetMapping("/")
    public ResponseEntity<List<KeynoteDTO>> getAll() {
        return ResponseEntity.ok(keynoteService.getAllKeynotes());
    }

    @GetMapping("/{id}")
    public ResponseEntity<KeynoteDTO> getById(@PathVariable Long id) {
        return ResponseEntity.ok(keynoteService.getKeynoteById(id));
    }

    @PostMapping
    public ResponseEntity<KeynoteDTO> createKeynote(@RequestBody KeynoteDTO keynoteDTO) {
        KeynoteDTO createdKeynote = keynoteService.createKeynote(keynoteDTO);
        return new ResponseEntity<>(createdKeynote, HttpStatus.CREATED);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteKeynote(@PathVariable Long id) {
        keynoteService.deleteKeynote(id);
        return ResponseEntity.noContent().build();
    }

}
