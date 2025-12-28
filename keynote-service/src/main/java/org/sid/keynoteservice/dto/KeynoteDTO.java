package org.sid.keynoteservice.dto;

public record KeynoteDTO(
        Long id,
        String nom,
        String prenom,
        String email,
        String function
) {}
