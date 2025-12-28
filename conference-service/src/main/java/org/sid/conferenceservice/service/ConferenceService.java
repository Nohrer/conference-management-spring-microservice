package org.sid.conferenceservice.service;

import org.sid.conferenceservice.client.KeynoteDTO;
import org.sid.conferenceservice.client.KeynoteServiceClient;
import org.sid.conferenceservice.dto.ConferenceRequestDTO;
import org.sid.conferenceservice.dto.ConferenceResponseDTO;
import org.sid.conferenceservice.dto.ReviewDTO;
import org.sid.conferenceservice.entities.Conference;
import org.sid.conferenceservice.mapper.ConferenceMapper;
import org.sid.conferenceservice.mapper.ReviewMapper;
import org.sid.conferenceservice.repository.ConferenceRepository;
import org.sid.conferenceservice.repository.ReviewRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class ConferenceService {

    private final ConferenceRepository conferenceRepository;
    private final ReviewRepository reviewRepository;
    private final ConferenceMapper conferenceMapper;
    private final ReviewMapper reviewMapper;
    private final KeynoteServiceClient keynoteServiceClient; // Client Feign

    public ConferenceService(ConferenceRepository conferenceRepository, ReviewRepository reviewRepository, ConferenceMapper conferenceMapper, ReviewMapper reviewMapper, KeynoteServiceClient keynoteServiceClient) {
        this.conferenceRepository = conferenceRepository;
        this.reviewRepository = reviewRepository;
        this.conferenceMapper = conferenceMapper;
        this.reviewMapper = reviewMapper;
        this.keynoteServiceClient = keynoteServiceClient;
    }

    public ConferenceResponseDTO getConferenceDetails(Long id) {
        // 1. Trouver la conférence
        Conference conference = conferenceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Conférence non trouvée"));

        // 2. Appeler KEYNOTE-SERVICE via Feign
        KeynoteDTO keynote = keynoteServiceClient.getKeynoteById(conference.getKeynoteId());

        // 3. Récupérer les reviews (déjà dans l'entité, ou via ReviewRepo)
        List<ReviewDTO> reviews = reviewMapper.fromReviewList(conference.getReviews());

        // 4. Mapper le tout
        return conferenceMapper.toConferenceResponseDTO(conference, keynote, reviews);
    }

    public Conference createConference(ConferenceRequestDTO requestDTO) {
        Conference conference = conferenceMapper.toConference(requestDTO);
        return conferenceRepository.save(conference);
    }
}
