package org.sid.keynoteservice.entities;

import jakarta.persistence.*;
import lombok.*;

@Entity @Getter
@Setter @NoArgsConstructor @AllArgsConstructor
public class Keynote {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String lastName;
    private String firstName;
    @Column(unique = true)
    private String email;
    private String function;

}
