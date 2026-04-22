package com.kickball.backend.controllers;

import com.kickball.backend.domain.SeasonDTO;
import com.kickball.backend.domain.SeasonDetailsDTO;
import com.kickball.backend.services.SeasonService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tools.jackson.databind.json.JsonMapper;

import java.util.List;

@RestController
@RequestMapping("/api/seasons")
public class SeasonController {

    private final SeasonService seasonService;
    private final JsonMapper jsonMapper;

    public SeasonController(SeasonService seasonService, JsonMapper jsonMapper) {
        this.seasonService = seasonService;
        this.jsonMapper = jsonMapper;
    }

    @GetMapping
    public List<SeasonDTO> getAllSeasons() {
        return seasonService.getAllSeasons().stream()
                .map((com.kickball.backend.entities.Season season) -> jsonMapper.convertValue(season, SeasonDTO.class))
                .toList();
    }

    @GetMapping("/{id}")
    public SeasonDetailsDTO getSeason(@PathVariable Long id) {
        return jsonMapper.convertValue(seasonService.getSeasonById(id), SeasonDetailsDTO.class);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public SeasonDTO createSeason(@RequestBody SeasonDTO seasonDTO) {
        return jsonMapper.convertValue(seasonService.createSeason(seasonDTO), SeasonDTO.class);
    }

    @PutMapping("/{id}")
    public SeasonDTO updateSeason(@PathVariable Long id, @RequestBody SeasonDTO seasonDTO) {
        return jsonMapper.convertValue(seasonService.updateSeason(id, seasonDTO), SeasonDTO.class);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteSeason(@PathVariable Long id) {
        seasonService.deleteSeason(id);
    }
}
