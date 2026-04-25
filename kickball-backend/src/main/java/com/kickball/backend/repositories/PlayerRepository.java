package com.kickball.backend.repositories;

import com.kickball.backend.entities.Player;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PlayerRepository extends JpaRepository<Player, Long> {
     Player findByName(String name);
     List<Player> findByTeamId(Long teamId);
}
