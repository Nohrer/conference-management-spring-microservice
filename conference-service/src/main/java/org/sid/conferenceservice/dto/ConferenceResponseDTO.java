package org.sid.conferenceservice.dto;



import org.sid.conferenceservice.client.KeynoteDTO;

import java.time.LocalDate;
import java.util.List;

public record ConferenceResponseDTO(
        Long id,
        String titre,
        String type,
        LocalDate date,
        int duree,
        int nombreInscrits,
        double score,
        KeynoteDTO keynote,
        List<ReviewDTO> reviews
) {
}
