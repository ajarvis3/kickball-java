package com.kickball.backend.controllers;

import com.kickball.backend.domain.TeamDTO;
import com.kickball.backend.domain.TeamDetailsDTO;
import com.kickball.backend.services.TeamService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tools.jackson.databind.json.JsonMapper;

import java.util.List;

@RestController
@RequestMapping("/api/teams")
public class TeamController {

    private final TeamService teamService;
    private final JsonMapper jsonMapper;

    public TeamController(TeamService teamService, JsonMapper jsonMapper) {
        this.teamService = teamService;
        this.jsonMapper = jsonMapper;
    }

    @GetMapping
    public List<TeamDTO> getAllTeams() {
        return teamService.getAllTeams().stream()
                .map((com.kickball.backend.entities.Team team) -> jsonMapper.convertValue(team, TeamDTO.class))
                .toList();
    }

    @GetMapping("/{id}")
    public TeamDetailsDTO getTeam(@PathVariable Long id) {
        return jsonMapper.convertValue(teamService.getTeamById(id), TeamDetailsDTO.class);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public TeamDTO createTeam(@RequestBody TeamDTO teamDTO) {
        return jsonMapper.convertValue(teamService.createTeam(teamDTO), TeamDTO.class);
    }

    @PutMapping("/{id}")
    public TeamDTO updateTeam(@PathVariable Long id, @RequestBody TeamDTO teamDTO) {
        return jsonMapper.convertValue(teamService.updateTeam(id, teamDTO), TeamDTO.class);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteTeam(@PathVariable Long id) {
        teamService.deleteTeam(id);
    }
}
