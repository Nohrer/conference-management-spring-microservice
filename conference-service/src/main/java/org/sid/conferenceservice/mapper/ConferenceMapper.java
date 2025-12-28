package org.sid.conferenceservice.mapper;

import org.sid.conferenceservice.client.KeynoteDTO;
import org.sid.conferenceservice.dto.ConferenceRequestDTO;
import org.sid.conferenceservice.dto.ConferenceResponseDTO;
import org.sid.conferenceservice.dto.ReviewDTO;
import org.sid.conferenceservice.entities.Conference;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ConferenceMapper {

    private final ReviewMapper reviewMapper;

    public ConferenceMapper(ReviewMapper reviewMapper) {
        this.reviewMapper = reviewMapper;
    }

    public Conference toConference(ConferenceRequestDTO dto) {
        if (dto == null) return null;
        Conference conf = new Conference();
        conf.setTitle(dto.titre());
        conf.setType(dto.type());
        conf.setDate(dto.date());
        conf.setDuration(dto.duration());
        conf.setKeynoteId(dto.keynoteId());
        // Initialiser les valeurs par défaut
        conf.setSubscribersNumber(0);
        conf.setScore(0.0);
        return conf;
    }

    public ConferenceResponseDTO toConferenceResponseDTO(Conference conf, KeynoteDTO keynote) {
        List<ReviewDTO> reviewDTOs = reviewMapper.fromReviewList(conf.getReviews());
        return new ConferenceResponseDTO(
                conf.getId(),
                conf.getTitle(),
                conf.getType(),
                conf.getDate(),
                conf.getDuration(),
                conf.getSubscribersNumber(),
                conf.getScore(),
                keynote, // Objet récupéré via Feign
                reviewDTOs
        );
    }

    public ConferenceResponseDTO toConferenceResponseDTO(Conference conf, KeynoteDTO keynote, List<ReviewDTO> reviews) {
        return new ConferenceResponseDTO(
                conf.getId(),
                conf.getTitle(),
                conf.getType(),
                conf.getDate(),
                conf.getDuration(),
                conf.getSubscribersNumber(),
                conf.getScore(),
                keynote, // Objet récupéré via Feign
                reviews
        );
    }
}