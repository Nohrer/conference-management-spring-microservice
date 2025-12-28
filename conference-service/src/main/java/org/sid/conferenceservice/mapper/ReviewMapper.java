package org.sid.conferenceservice.mapper;

import org.sid.conferenceservice.dto.ReviewDTO;
import org.sid.conferenceservice.entities.Review;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class ReviewMapper {
    public ReviewDTO fromReview(Review review) {
        if (review == null) {
            return null;
        }
        return new ReviewDTO(
                review.getId(),
                review.getDate(),
                review.getTexte(),
                review.getNote()
        );
    }

    public Review toReview(ReviewDTO dto) {
        if (dto == null) {
            return null;
        }
        Review review = new Review();
        review.setId(dto.id());
        review.setDate(dto.date());
        review.setTexte(dto.texte());
        review.setNote(dto.note());
        return review;
    }

    public List<ReviewDTO> fromReviewList(List<Review> reviews) {
        if (reviews == null) {
            return null;
        }
        return reviews.stream()
                .map(this::fromReview)
                .collect(Collectors.toList());
    }
}