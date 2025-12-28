package org.sid.conferenceservice.client;

public record KeynoteDTO(
        Long id,
        String nom,
        String prenom,
        String email,
        String function
) {}
