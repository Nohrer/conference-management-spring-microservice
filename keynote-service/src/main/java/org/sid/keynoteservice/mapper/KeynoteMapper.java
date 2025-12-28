package org.sid.keynoteservice.mapper;

import org.sid.keynoteservice.dto.KeynoteDTO;
import org.sid.keynoteservice.entities.Keynote;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;


@Component
public class KeynoteMapper {

    /**
     * Convertit une Entité Keynote en son DTO (Record).
     * On doit appeler le constructeur du record.
     */
    public KeynoteDTO fromKeynote(Keynote keynote) {
        if (keynote == null) {
            return null;
        }

        return new KeynoteDTO(
                keynote.getId(),
                keynote.getLastName(),
                keynote.getFirstName(),
                keynote.getEmail(),
                keynote.getFunction()
        );
    }

    /**
     * Convertit un DTO (Record) Keynote en son Entité.
     * On utilise les "getters" du record (ex: dto.nom()) pour peupler l'entité.
     */
    public Keynote toKeynote(KeynoteDTO dto) {
        if (dto == null) {
            return null;
        }

        Keynote keynote = new Keynote();
        keynote.setId(dto.id()); // Note: on ne met pas l'ID pour une création
        keynote.setLastName(dto.nom());
        keynote.setFirstName(dto.prenom());
        keynote.setEmail(dto.email());
        keynote.setFunction(dto.function());
        return keynote;
    }

    /**
     * Convertit une liste d'Entités en une liste de DTOs.
     * (Cette méthode ne change pas)
     */
    public List<KeynoteDTO> fromKeynoteList(List<Keynote> keynotes) {
        return keynotes.stream()
                .map(this::fromKeynote)
                .collect(Collectors.toList());
    }
}