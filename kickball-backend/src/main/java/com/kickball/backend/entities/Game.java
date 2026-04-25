package com.kickball.backend.entities;

import jakarta.persistence.*;

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.Arrays;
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

    private Integer currentInning;

    private String inningHalf;

    private Integer currentOuts;

    @ElementCollection
    @CollectionTable(
            name = "game_home_runs_by_inning",
            joinColumns = @JoinColumn(name = "game_id")
    )
    private List<Integer> homeRunsByInning;

    @ElementCollection
    @CollectionTable(
            name = "game_away_runs_by_inning",
            joinColumns = @JoinColumn(name = "game_id")
    )
    private List<Integer> awayRunsByInning;

    @ElementCollection
    @CollectionTable(
            name = "game_base_runners",
            joinColumns = @JoinColumn(name = "game_id")
    )
    private List<Long> baseRunnerPlayerIds;

    private Boolean completed;

    private String completionReason;

    private Boolean ignoreMaxInnings;

    private Boolean ignoreMercyRule;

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
        currentInning = 1;
        inningHalf = "TOP";
        currentOuts = 0;
        homeRunsByInning = new ArrayList<>();
        awayRunsByInning = new ArrayList<>();
        baseRunnerPlayerIds = new ArrayList<>(Arrays.asList(null, null, null));
        completed = false;
        completionReason = "";
        ignoreMaxInnings = false;
        ignoreMercyRule = false;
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

    public Integer getCurrentInning() {
        return currentInning;
    }

    public void setCurrentInning(Integer currentInning) {
        this.currentInning = currentInning;
    }

    public String getInningHalf() {
        return inningHalf;
    }

    public void setInningHalf(String inningHalf) {
        this.inningHalf = inningHalf;
    }

    public Integer getCurrentOuts() {
        return currentOuts;
    }

    public void setCurrentOuts(Integer currentOuts) {
        this.currentOuts = currentOuts;
    }

    public List<Integer> getHomeRunsByInning() {
        return homeRunsByInning;
    }

    public void setHomeRunsByInning(List<Integer> homeRunsByInning) {
        this.homeRunsByInning = homeRunsByInning;
    }

    public List<Integer> getAwayRunsByInning() {
        return awayRunsByInning;
    }

    public void setAwayRunsByInning(List<Integer> awayRunsByInning) {
        this.awayRunsByInning = awayRunsByInning;
    }

    public List<Long> getBaseRunnerPlayerIds() {
        return baseRunnerPlayerIds;
    }

    public void setBaseRunnerPlayerIds(List<Long> baseRunnerPlayerIds) {
        this.baseRunnerPlayerIds = baseRunnerPlayerIds;
    }

    public Boolean getCompleted() {
        return completed;
    }

    public void setCompleted(Boolean completed) {
        this.completed = completed;
    }

    public String getCompletionReason() {
        return completionReason;
    }

    public void setCompletionReason(String completionReason) {
        this.completionReason = completionReason;
    }

    public Boolean getIgnoreMaxInnings() {
        return ignoreMaxInnings;
    }

    public void setIgnoreMaxInnings(Boolean ignoreMaxInnings) {
        this.ignoreMaxInnings = ignoreMaxInnings;
    }

    public Boolean getIgnoreMercyRule() {
        return ignoreMercyRule;
    }

    public void setIgnoreMercyRule(Boolean ignoreMercyRule) {
        this.ignoreMercyRule = ignoreMercyRule;
    }
}
