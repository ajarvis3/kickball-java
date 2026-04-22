package com.kickball.backend.repositories;

import com.kickball.backend.entities.League;
import com.kickball.backend.entities.LeagueRules;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LeagueRulesRepository extends JpaRepository<LeagueRules, Long> {
    List<LeagueRules> findByLeagueId(Long leagueId);
    LeagueRules findTopByLeagueOrderByVersionDesc(League league);
    LeagueRules findTopByLeagueIdOrderByVersionDesc(Long leagueId);
}
