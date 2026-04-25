package com.kickball.backend.services;

import com.kickball.backend.domain.AtBatsDTO;
import com.kickball.backend.entities.AtBats;
import com.kickball.backend.entities.Game;
import com.kickball.backend.entities.Player;
import com.kickball.backend.repositories.AtBatsRepository;
import com.kickball.backend.repositories.GameRepository;
import com.kickball.backend.repositories.PlayerRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class AtBatsService {

    private final AtBatsRepository atBatsRepository;
    private final GameRepository gameRepository;
    private final PlayerRepository playerRepository;
    private final GameStateService gameStateService;

    public AtBatsService(
            AtBatsRepository atBatsRepository,
            GameRepository gameRepository,
            PlayerRepository playerRepository,
            GameStateService gameStateService
    ) {
        this.atBatsRepository = atBatsRepository;
        this.gameRepository = gameRepository;
        this.playerRepository = playerRepository;
        this.gameStateService = gameStateService;
    }

    public List<AtBats> getAllAtBats() {
        return atBatsRepository.findAll();
    }

    public AtBats getAtBatsById(Long id) {
        return ServiceSupport.requireEntity(atBatsRepository, id, "AtBats");
    }

    @Transactional
    public AtBats createAtBats(AtBatsDTO atBatsDTO) {
        AtBats atBats = new AtBats();
        applyChanges(atBats, atBatsDTO);
        AtBats savedAtBats = atBatsRepository.save(atBats);
        gameStateService.rebuildGameState(savedAtBats.getGameId());
        return getAtBatsById(savedAtBats.getId());
    }

    @Transactional
    public AtBats updateAtBats(Long id, AtBatsDTO atBatsDTO) {
        AtBats atBats = getAtBatsById(id);
        applyChanges(atBats, atBatsDTO);
        AtBats savedAtBats = atBatsRepository.save(atBats);
        gameStateService.rebuildGameState(savedAtBats.getGameId());
        return getAtBatsById(savedAtBats.getId());
    }

    @Transactional
    public void deleteAtBats(Long id) {
        AtBats atBats = getAtBatsById(id);
        Long gameId = atBats.getGameId();
        atBatsRepository.delete(atBats);
        gameStateService.rebuildGameState(gameId);
    }

    private void applyChanges(AtBats atBats, AtBatsDTO atBatsDTO) {
        Game game = ServiceSupport.requireEntity(gameRepository, atBatsDTO.getGameId(), "Game");
        Player player = ServiceSupport.requireEntity(playerRepository, atBatsDTO.getPlayerId(), "Player");
        atBats.setGame(game);
        atBats.setPlayer(player);
        atBats.setCount(atBatsDTO.getCount());
        atBats.setOutcome(atBatsDTO.getOutcome());
        atBats.setRbis(atBatsDTO.getRbis());
        atBats.setOuts(atBatsDTO.getOuts());
        atBats.setBases(atBatsDTO.getBases());
    }
}
