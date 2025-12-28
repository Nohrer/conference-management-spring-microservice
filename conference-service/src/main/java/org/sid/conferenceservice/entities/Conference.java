package org.sid.conferenceservice.entities;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Data
public class Conference {
    @Id
    @GeneratedValue
    private Long id;
    private String title;
    private String type; // ACADEMIQUE ou COMMERCIALE
    private LocalDate date;
    private int duration;
    private int subscribersNumber;
    private double score; // Peut être calculé à partir des reviews

    // ID du conférencier géré par keynote-service
    private Long keynoteId;

    @OneToMany(mappedBy = "conference", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Review> reviews = new ArrayList<>();
}

