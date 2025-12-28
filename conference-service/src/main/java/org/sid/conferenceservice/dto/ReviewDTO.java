package org.sid.conferenceservice.dto;

import java.time.LocalDate;

public record ReviewDTO(Long id, LocalDate date, String texte, int note) {
}
