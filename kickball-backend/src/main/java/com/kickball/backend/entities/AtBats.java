package com.kickball.backend.entities;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "atbats")
public class AtBats {
    @Id
    @GeneratedValue
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "game_id")
    private Game game;

    @ManyToOne(optional = false)
    @JoinColumn(name = "player_id")
    private Player player;

    @ElementCollection
    @CollectionTable(
            name = "atbat_count",
            joinColumns = @JoinColumn(name = "atbats_id")
    )
    private List<Integer> count;

    private String outcome;

    private Integer rbis;

    private Integer outs;

    private Integer bases;

    public AtBats() {
        count = new ArrayList<>();
        outcome = "";
        rbis = 0;
        outs = 0;
        bases = 0;
    }

    public AtBats(Game game, Player player) {
        this.game = game;
        this.player = player;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Game getGame() {
        return game;
    }

    public Long getGameId() {
        return game != null ? game.getId() : null;
    }

    public void setGame(Game game) {
        this.game = game;
    }

    public Player getPlayer() {
        return player;
    }

    public Long getPlayerId() {
        return player != null ? player.getId() : null;
    }

    public void setPlayer(Player player) {
        this.player = player;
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
