package com.kickball.backend.domain;

import java.util.List;

public class GameDetailsDTO extends GameDTO {
    private List<AtBatsDTO> atbats;

    public List<AtBatsDTO> getAtbats() {
        return atbats;
    }

    public void setAtbats(List<AtBatsDTO> atbats) {
        this.atbats = atbats;
    }
}
