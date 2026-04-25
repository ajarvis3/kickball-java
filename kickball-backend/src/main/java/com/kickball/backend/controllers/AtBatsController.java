package com.kickball.backend.controllers;

import com.kickball.backend.domain.AtBatsDTO;
import com.kickball.backend.services.AtBatsService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tools.jackson.databind.json.JsonMapper;

import java.util.List;

@RestController
@RequestMapping("/api/at-bats")
public class AtBatsController {

    private final AtBatsService atBatsService;
    private final JsonMapper jsonMapper;

    public AtBatsController(AtBatsService atBatsService, JsonMapper jsonMapper) {
        this.atBatsService = atBatsService;
        this.jsonMapper = jsonMapper;
    }

    @GetMapping
    public List<AtBatsDTO> getAllAtBats() {
        return atBatsService.getAllAtBats().stream()
                .map((com.kickball.backend.entities.AtBats atBats) -> jsonMapper.convertValue(atBats, AtBatsDTO.class))
                .toList();
    }

    @GetMapping("/{id}")
    public AtBatsDTO getAtBats(@PathVariable Long id) {
        return jsonMapper.convertValue(atBatsService.getAtBatsById(id), AtBatsDTO.class);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AtBatsDTO createAtBats(@RequestBody AtBatsDTO atBatsDTO) {
        return jsonMapper.convertValue(atBatsService.createAtBats(atBatsDTO), AtBatsDTO.class);
    }

    @PutMapping("/{id}")
    public AtBatsDTO updateAtBats(@PathVariable Long id, @RequestBody AtBatsDTO atBatsDTO) {
        return jsonMapper.convertValue(atBatsService.updateAtBats(id, atBatsDTO), AtBatsDTO.class);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteAtBats(@PathVariable Long id) {
        atBatsService.deleteAtBats(id);
    }
}
