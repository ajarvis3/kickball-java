package com.kickball.backend.services;

import com.kickball.backend.domain.PlayerDTO;
import com.kickball.backend.entities.Player;
import com.kickball.backend.entities.Team;
import com.kickball.backend.repositories.PlayerRepository;
import com.kickball.backend.repositories.TeamRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PlayerService {

    private final PlayerRepository playerRepository;
    private final TeamRepository teamRepository;

    public PlayerService(PlayerRepository playerRepository, TeamRepository teamRepository) {
        this.playerRepository = playerRepository;
        this.teamRepository = teamRepository;
    }

    public List<Player> getAllPlayers() {
        return playerRepository.findAll();
    }

    public Player getPlayerById(Long id) {
        return ServiceSupport.requireEntity(playerRepository, id, "Player");
    }

    public Player createPlayer(PlayerDTO playerDTO) {
        Player player = new Player();
        applyChanges(player, playerDTO);
        return playerRepository.save(player);
    }

    public Player updatePlayer(Long id, PlayerDTO playerDTO) {
        Player player = getPlayerById(id);
        applyChanges(player, playerDTO);
        return playerRepository.save(player);
    }

    public void deletePlayer(Long id) {
        playerRepository.delete(getPlayerById(id));
    }

    private void applyChanges(Player player, PlayerDTO playerDTO) {
        Team team = playerDTO.getTeamId() == null
                ? null
                : ServiceSupport.requireEntity(teamRepository, playerDTO.getTeamId(), "Team");
        player.setName(playerDTO.getName());
        player.setTeam(team);
    }
}
