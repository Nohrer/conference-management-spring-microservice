package org.sid.keynoteservice.repository;

import org.sid.keynoteservice.entities.Keynote;
import org.springframework.data.jpa.repository.JpaRepository;

public interface KeynoteRepository extends JpaRepository<Keynote,Long> {
}
