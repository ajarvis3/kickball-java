package com.kickball.backend.services;

import com.kickball.backend.domain.GameDTO;
import com.kickball.backend.entities.Game;
import com.kickball.backend.entities.Season;
import com.kickball.backend.entities.Team;
import com.kickball.backend.repositories.GameRepository;
import com.kickball.backend.repositories.SeasonRepository;
import com.kickball.backend.repositories.TeamRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GameService {

    private final GameRepository gameRepository;
    private final SeasonRepository seasonRepository;
    private final TeamRepository teamRepository;

    public GameService(GameRepository gameRepository, SeasonRepository seasonRepository, TeamRepository teamRepository) {
        this.gameRepository = gameRepository;
        this.seasonRepository = seasonRepository;
        this.teamRepository = teamRepository;
    }

    public List<Game> getAllGames() {
        return gameRepository.findAll();
    }

    public Game getGameById(Long id) {
        return ServiceSupport.requireEntity(gameRepository, id, "Game");
    }

    public Game createGame(GameDTO gameDTO) {
        Game game = new Game();
        applyChanges(game, gameDTO);
        return gameRepository.save(game);
    }

    public Game updateGame(Long id, GameDTO gameDTO) {
        Game game = getGameById(id);
        applyChanges(game, gameDTO);
        return gameRepository.save(game);
    }

    public void deleteGame(Long id) {
        gameRepository.delete(getGameById(id));
    }

    private void applyChanges(Game game, GameDTO gameDTO) {
        Season season = gameDTO.getSeasonId() == null
                ? null
                : ServiceSupport.requireEntity(seasonRepository, gameDTO.getSeasonId(), "Season");
        Team homeTeam = gameDTO.getHomeTeamId() == null
                ? null
                : ServiceSupport.requireEntity(teamRepository, gameDTO.getHomeTeamId(), "Team");
        Team awayTeam = gameDTO.getAwayTeamId() == null
                ? null
                : ServiceSupport.requireEntity(teamRepository, gameDTO.getAwayTeamId(), "Team");

        game.setSeason(season);
        game.setHomeTeam(homeTeam);
        game.setAwayTeam(awayTeam);
        game.setHomeScore(gameDTO.getHomeScore());
        game.setAwayScore(gameDTO.getAwayScore());
        game.setGameTime(gameDTO.getGameTime());
        game.setCurrentInning(gameDTO.getCurrentInning() != null ? gameDTO.getCurrentInning() : 1);
        game.setInningHalf(gameDTO.getInningHalf() != null ? gameDTO.getInningHalf() : "TOP");
        game.setCurrentOuts(gameDTO.getCurrentOuts() != null ? gameDTO.getCurrentOuts() : 0);
        game.setHomeRunsByInning(gameDTO.getHomeRunsByInning() != null ? gameDTO.getHomeRunsByInning() : game.getHomeRunsByInning());
        game.setAwayRunsByInning(gameDTO.getAwayRunsByInning() != null ? gameDTO.getAwayRunsByInning() : game.getAwayRunsByInning());
        game.setBaseRunnerPlayerIds(gameDTO.getBaseRunnerPlayerIds() != null ? gameDTO.getBaseRunnerPlayerIds() : game.getBaseRunnerPlayerIds());
        game.setCompleted(gameDTO.getCompleted() != null ? gameDTO.getCompleted() : false);
        game.setCompletionReason(gameDTO.getCompletionReason() != null ? gameDTO.getCompletionReason() : "");
        game.setIgnoreMaxInnings(gameDTO.getIgnoreMaxInnings() != null ? gameDTO.getIgnoreMaxInnings() : false);
        game.setIgnoreMercyRule(gameDTO.getIgnoreMercyRule() != null ? gameDTO.getIgnoreMercyRule() : false);
    }
}
