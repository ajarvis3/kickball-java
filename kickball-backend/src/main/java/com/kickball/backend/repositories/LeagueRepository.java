package com.kickball.backend.repositories;

import com.kickball.backend.entities.League;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LeagueRepository extends JpaRepository<League, Long> {
    List<League> findByName(String name);
}
