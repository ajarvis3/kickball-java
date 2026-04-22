package com.kickball.backend.controllers;

import com.kickball.backend.domain.LeagueDTO;
import com.kickball.backend.domain.LeagueDetailsDTO;
import com.kickball.backend.services.LeagueService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tools.jackson.databind.json.JsonMapper;

import java.util.List;

@RestController
@RequestMapping("/api/leagues")
public class LeagueController {

    private final LeagueService leagueService;
    private final JsonMapper jsonMapper;

    public LeagueController(LeagueService leagueService, JsonMapper jsonMapper) {
        this.leagueService = leagueService;
        this.jsonMapper = jsonMapper;
    }

    @GetMapping
    public List<LeagueDTO> getAllLeagues() {
        return leagueService.getAllLeagues().stream()
                .map((com.kickball.backend.entities.League league) -> jsonMapper.convertValue(league, LeagueDTO.class))
                .toList();
    }

    @GetMapping("/{id}")
    public LeagueDetailsDTO getLeague(@PathVariable Long id) {
        return jsonMapper.convertValue(leagueService.getLeagueById(id), LeagueDetailsDTO.class);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public LeagueDTO createLeague(@RequestBody LeagueDTO leagueDTO) {
        return jsonMapper.convertValue(leagueService.createLeague(leagueDTO), LeagueDTO.class);
    }

    @PutMapping("/{id}")
    public LeagueDTO updateLeague(@PathVariable Long id, @RequestBody LeagueDTO leagueDTO) {
        return jsonMapper.convertValue(leagueService.updateLeague(id, leagueDTO), LeagueDTO.class);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteLeague(@PathVariable Long id) {
        leagueService.deleteLeague(id);
    }
}
