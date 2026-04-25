package com.kickball.backend.controllers;

import com.kickball.backend.domain.GameDTO;
import com.kickball.backend.domain.GameDetailsDTO;
import com.kickball.backend.services.GameService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tools.jackson.databind.json.JsonMapper;

import java.util.List;

@RestController
@RequestMapping("/api/games")
public class GameController {

    private final GameService gameService;
    private final JsonMapper jsonMapper;

    public GameController(GameService gameService, JsonMapper jsonMapper) {
        this.gameService = gameService;
        this.jsonMapper = jsonMapper;
    }

    @GetMapping
    public List<GameDTO> getAllGames() {
        return gameService.getAllGames().stream()
                .map((com.kickball.backend.entities.Game game) -> jsonMapper.convertValue(game, GameDTO.class))
                .toList();
    }

    @GetMapping("/{id}")
    public GameDetailsDTO getGame(@PathVariable Long id) {
        return jsonMapper.convertValue(gameService.getGameById(id), GameDetailsDTO.class);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public GameDTO createGame(@RequestBody GameDTO gameDTO) {
        return jsonMapper.convertValue(gameService.createGame(gameDTO), GameDTO.class);
    }

    @PutMapping("/{id}")
    public GameDTO updateGame(@PathVariable Long id, @RequestBody GameDTO gameDTO) {
        return jsonMapper.convertValue(gameService.updateGame(id, gameDTO), GameDTO.class);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteGame(@PathVariable Long id) {
        gameService.deleteGame(id);
    }
}
