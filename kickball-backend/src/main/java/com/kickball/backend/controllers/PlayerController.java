package com.kickball.backend.controllers;

import com.kickball.backend.domain.PlayerDTO;
import com.kickball.backend.services.PlayerService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tools.jackson.databind.json.JsonMapper;

import java.util.List;

@RestController
@RequestMapping("/api/players")
public class PlayerController {

    private final PlayerService playerService;
    private final JsonMapper jsonMapper;

    public PlayerController(PlayerService playerService, JsonMapper jsonMapper) {
        this.playerService = playerService;
        this.jsonMapper = jsonMapper;
    }

    @GetMapping
    public List<PlayerDTO> getAllPlayers() {
        return playerService.getAllPlayers().stream()
                .map((com.kickball.backend.entities.Player player) -> jsonMapper.convertValue(player, PlayerDTO.class))
                .toList();
    }

    @GetMapping("/{id}")
    public PlayerDTO getPlayer(@PathVariable Long id) {
        return jsonMapper.convertValue(playerService.getPlayerById(id), PlayerDTO.class);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public PlayerDTO createPlayer(@RequestBody PlayerDTO playerDTO) {
        return jsonMapper.convertValue(playerService.createPlayer(playerDTO), PlayerDTO.class);
    }

    @PutMapping("/{id}")
    public PlayerDTO updatePlayer(@PathVariable Long id, @RequestBody PlayerDTO playerDTO) {
        return jsonMapper.convertValue(playerService.updatePlayer(id, playerDTO), PlayerDTO.class);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletePlayer(@PathVariable Long id) {
        playerService.deletePlayer(id);
    }
}
