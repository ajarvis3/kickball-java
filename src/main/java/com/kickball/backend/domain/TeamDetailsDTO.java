package com.kickball.backend.domain;

import java.util.List;

public class TeamDetailsDTO extends TeamDTO {
    private List<PlayerDTO> players;

    public List<PlayerDTO> getPlayers() {
        return players;
    }

    public void setPlayers(List<PlayerDTO> players) {
        this.players = players;
    }
}
