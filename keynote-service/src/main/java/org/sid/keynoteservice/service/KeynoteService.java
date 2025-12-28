package org.sid.keynoteservice.service;

import org.sid.keynoteservice.dto.KeynoteDTO;
import org.sid.keynoteservice.entities.Keynote;
import org.sid.keynoteservice.mapper.KeynoteMapper;
import org.sid.keynoteservice.repository.KeynoteRepository;
import org.springframework.data.rest.webmvc.ResourceNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class KeynoteService {

    private final KeynoteRepository keynoteRepository;
    private final KeynoteMapper keynoteMapper; // Injection du mapper

    // Injection via le constructeur
    public KeynoteService(KeynoteRepository keynoteRepository, KeynoteMapper keynoteMapper) {
        this.keynoteRepository = keynoteRepository;
        this.keynoteMapper = keynoteMapper;
    }

    public List<KeynoteDTO> getAllKeynotes() {
        List<Keynote> keynotes = keynoteRepository.findAll();
        // Utilisation du mapper pour traduire la liste
        return keynoteMapper.fromKeynoteList(keynotes);
    }

    public KeynoteDTO getKeynoteById(Long id) {
        Keynote keynote = keynoteRepository.findById(id).orElseThrow();
        // Utilisation du mapper pour traduire l'objet
        return keynoteMapper.fromKeynote(keynote);
    }

    public KeynoteDTO createKeynote(KeynoteDTO dto) {
        // Traduction DTO -> Entité avant de sauvegarder
        Keynote keynote = keynoteMapper.toKeynote(dto);
        Keynote savedKeynote = keynoteRepository.save(keynote);
        // Re-traduction Entité -> DTO pour la réponse
        return keynoteMapper.fromKeynote(savedKeynote);
    }
    public void deleteKeynote(Long id) {
        if (!keynoteRepository.existsById(id)) {
            throw new ResourceNotFoundException("Keynote non trouvé avec l'id : " + id);
        }
        keynoteRepository.deleteById(id);
    }
}
