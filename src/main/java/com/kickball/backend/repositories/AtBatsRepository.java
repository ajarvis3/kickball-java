package com.kickball.backend.repositories;

import com.kickball.backend.entities.*;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AtBatsRepository extends JpaRepository<AtBats, Long> {
    AtBats findByGameId(Game game);
    AtBats findByPlayer(Player player);
    AtBats findByPlayerAndSeason(Player player, Season season);
}
