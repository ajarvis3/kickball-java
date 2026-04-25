package com.kickball.backend.repositories;

import com.kickball.backend.entities.Game;
import com.kickball.backend.entities.Season;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface GameRepository extends JpaRepository<Game, Long> {
    List<Game> findByHomeTeamIdOrAwayTeamId(Long homeTeamId, Long awayTeamId);
    List<Game> findBySeason(Season season);

    @Query("""
        select g from Game g
        where g.season = :season
          and (g.homeTeam.id = :teamId or g.awayTeam.id = :teamId)
    """
    )
    List<Game> findBySeasonAndTeamId(Season season, Long teamId);
}
