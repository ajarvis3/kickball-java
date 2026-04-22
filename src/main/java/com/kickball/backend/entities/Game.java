package com.kickball.backend.entities;

import jakarta.persistence.*;

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "games")
public class Game {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "season_id")
    private Season season;

    @ManyToOne
    @JoinColumn(name = "team_id")
    private Team homeTeam;

    @ManyToOne
    @JoinColumn(name = "team_id")
    private Team awayTeam;

    private Integer homeScore;
    private Integer awayScore;

    private OffsetDateTime gameTime;

    @OneToMany(
            mappedBy = "game",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private List<AtBats> atbats;

    public Game() {
        homeScore = 0;
        awayScore = 0;
        atbats = new ArrayList<>();
        gameTime = OffsetDateTime.now();
    }

    public Game(Team homeTeam, Team awayTeam) {
        this();
        this.homeTeam = homeTeam;
        this.awayTeam = awayTeam;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Season getSeason() {
        return season;
    }

    public Long getSeasonId() {
        return season != null ? season.getId() : null;
    }

    public void setSeason(Season season) {
        this.season = season;
    }

    public List<AtBats> getAtbats() {
        return atbats;
    }

    public void setAtbats(List<AtBats> atbats) {
        this.atbats = atbats;
    }

    // convenience method (recommended)
    public void addAtBat(AtBats atBat) {
        atbats.add(atBat);
        atBat.setGame(this);
    }

    public void removeAtBat(AtBats atBat) {
        atbats.remove(atBat);
        atBat.setGame(null);
    }

    public Team getHomeTeam() {
        return homeTeam;
    }

    public Long getHomeTeamId() {
        return homeTeam != null ? homeTeam.getId() : null;
    }

    public void setHomeTeam(Team homeTeam) {
        this.homeTeam = homeTeam;
    }

    public Team getAwayTeam() {
        return awayTeam;
    }

    public Long getAwayTeamId() {
        return awayTeam != null ? awayTeam.getId() : null;
    }

    public void setAwayTeam(Team awayTeam) {
        this.awayTeam = awayTeam;
    }

    public Integer getHomeScore() {
        return homeScore;
    }

    public void setHomeScore(Integer homeScore) {
        this.homeScore = homeScore;
    }

    public Integer getAwayScore() {
        return awayScore;
    }

    public void setAwayScore(Integer awayScore) {
        this.awayScore = awayScore;
    }

    public OffsetDateTime getGameTime() {
        return gameTime;
    }

    public void setGameTime(OffsetDateTime gameTime) {
        this.gameTime = gameTime;
    }
}
