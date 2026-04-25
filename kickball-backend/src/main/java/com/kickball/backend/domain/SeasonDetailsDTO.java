package com.kickball.backend.domain;

import java.util.List;

public class SeasonDetailsDTO extends SeasonDTO {
    private List<GameDTO> games;

    public List<GameDTO> getGames() {
        return games;
    }

    public void setGames(List<GameDTO> games) {
        this.games = games;
    }
}
