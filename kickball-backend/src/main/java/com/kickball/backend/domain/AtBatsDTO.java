package com.kickball.backend.domain;

import java.util.List;

public class AtBatsDTO {
    private Long id;
    private Long gameId;
    private Long playerId;
    private List<Integer> count;
    private String outcome;
    private Integer rbis;
    private Integer outs;
    private Integer bases;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getGameId() {
        return gameId;
    }

    public void setGameId(Long gameId) {
        this.gameId = gameId;
    }

    public Long getPlayerId() {
        return playerId;
    }

    public void setPlayerId(Long playerId) {
        this.playerId = playerId;
    }

    public List<Integer> getCount() {
        return count;
    }

    public void setCount(List<Integer> count) {
        this.count = count;
    }

    public String getOutcome() {
        return outcome;
    }

    public void setOutcome(String outcome) {
        this.outcome = outcome;
    }

    public Integer getRbis() {
        return rbis;
    }

    public void setRbis(Integer rbis) {
        this.rbis = rbis;
    }

    public Integer getOuts() {
        return outs;
    }

    public void setOuts(Integer outs) {
        this.outs = outs;
    }

    public Integer getBases() {
        return bases;
    }

    public void setBases(Integer bases) {
        this.bases = bases;
    }
}
