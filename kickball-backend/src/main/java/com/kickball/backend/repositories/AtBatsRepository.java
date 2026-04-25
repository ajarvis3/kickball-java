package com.kickball.backend.repositories;

import com.kickball.backend.entities.*;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AtBatsRepository extends JpaRepository<AtBats, Long> {
    List<AtBats> findByGame(Game game);
    List<AtBats> findByPlayer(Player player);
    List<AtBats> findByGameSeasonAndPlayer(Season season, Player player);
}
