package com.kickball.backend.repositories;

import com.kickball.backend.entities.League;
import com.kickball.backend.entities.Season;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SeasonRepository extends JpaRepository<Season, Long> {
    List<Season> findByLeagueId(Long leagueId);
    List<Season> findByLeague(League league);
}
