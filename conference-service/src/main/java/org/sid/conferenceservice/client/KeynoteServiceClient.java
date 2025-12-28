package org.sid.conferenceservice.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "KEYNOTE-SERVICE")
public interface KeynoteServiceClient {

    @GetMapping("/api/keynotes/{id}")
    // En cas d'échec, appelle la méthode "fallbackGetKeynote"
    KeynoteDTO getKeynoteById(@PathVariable("id") Long id);

    // Méthode de Fallback (doit avoir la même signature + Throwable)
    default KeynoteDTO fallbackGetKeynote(Long id, Throwable t) {
        // Log l'erreur : t.getMessage()
        // Retourne un objet par défaut pour ne pas planter l'appel
        return new KeynoteDTO(id, "N/A", "Conférencier Indisponible", "N/A", "N/A");
    }
}