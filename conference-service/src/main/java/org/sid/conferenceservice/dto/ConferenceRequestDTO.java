package org.sid.conferenceservice.dto;

import java.time.LocalDate;

public record ConferenceRequestDTO(String titre, String type, LocalDate date, int duration, Long keynoteId) {
}
