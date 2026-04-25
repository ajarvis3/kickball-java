package com.kickball.backend.domain;

import java.time.OffsetDateTime;
import java.util.List;

public class GameDTO {
    private Long id;
    private Long seasonId;
    private Long homeTeamId;
    private Long awayTeamId;
    private Integer homeScore;
    private Integer awayScore;
    private OffsetDateTime gameTime;
    private Integer currentInning;
    private String inningHalf;
    private Integer currentOuts;
    private List<Integer> homeRunsByInning;
    private List<Integer> awayRunsByInning;
    private List<Long> baseRunnerPlayerIds;
    private Boolean completed;
    private String completionReason;
    private Boolean ignoreMaxInnings;
    private Boolean ignoreMercyRule;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getSeasonId() {
        return seasonId;
    }

    public void setSeasonId(Long seasonId) {
        this.seasonId = seasonId;
    }

    public Long getHomeTeamId() {
        return homeTeamId;
    }

    public void setHomeTeamId(Long homeTeamId) {
        this.homeTeamId = homeTeamId;
    }

    public Long getAwayTeamId() {
        return awayTeamId;
    }

    public void setAwayTeamId(Long awayTeamId) {
        this.awayTeamId = awayTeamId;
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
