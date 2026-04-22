package com.kickball.backend.controllers;

import com.kickball.backend.domain.LeagueRulesDTO;
import com.kickball.backend.services.LeagueRulesService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tools.jackson.databind.json.JsonMapper;

import java.util.List;

@RestController
@RequestMapping("/api/league-rules")
public class LeagueRulesController {

    private final LeagueRulesService leagueRulesService;
    private final JsonMapper jsonMapper;

    public LeagueRulesController(LeagueRulesService leagueRulesService, JsonMapper jsonMapper) {
        this.leagueRulesService = leagueRulesService;
        this.jsonMapper = jsonMapper;
    }

    @GetMapping
    public List<LeagueRulesDTO> getAllLeagueRules() {
        return leagueRulesService.getAllLeagueRules().stream()
                .map((com.kickball.backend.entities.LeagueRules leagueRules) -> jsonMapper.convertValue(leagueRules, LeagueRulesDTO.class))
                .toList();
    }

    @GetMapping("/{id}")
    public LeagueRulesDTO getLeagueRules(@PathVariable Long id) {
        return jsonMapper.convertValue(leagueRulesService.getLeagueRulesById(id), LeagueRulesDTO.class);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public LeagueRulesDTO createLeagueRules(@RequestBody LeagueRulesDTO leagueRulesDTO) {
        return jsonMapper.convertValue(leagueRulesService.createLeagueRules(leagueRulesDTO), LeagueRulesDTO.class);
    }

    @PutMapping("/{id}")
    public LeagueRulesDTO updateLeagueRules(@PathVariable Long id, @RequestBody LeagueRulesDTO leagueRulesDTO) {
        return jsonMapper.convertValue(leagueRulesService.updateLeagueRules(id, leagueRulesDTO), LeagueRulesDTO.class);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteLeagueRules(@PathVariable Long id) {
        leagueRulesService.deleteLeagueRules(id);
    }
}
