package com.kickball.backend.domain;

import java.util.List;

public class LeagueRulesDTO {
    private Long id;
    private Long leagueId;
    private List<String> countTypes;
    private Integer outsPerInning;
    private Integer maxInnings;
    private Integer inningMercyRule;
    private Integer gameMercyRule;
    private Boolean allowTiedExtraInnings;
    private Boolean ignoreInningMercyRuleInFinalInning;
    private Integer version;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getLeagueId() {
        return leagueId;
    }

    public void setLeagueId(Long leagueId) {
        this.leagueId = leagueId;
    }

    public List<String> getCountTypes() {
        return countTypes;
    }

    public void setCountTypes(List<String> countTypes) {
        this.countTypes = countTypes;
    }

    public Integer getOutsPerInning() {
        return outsPerInning;
    }

    public void setOutsPerInning(Integer outsPerInning) {
        this.outsPerInning = outsPerInning;
    }

    public Integer getMaxInnings() {
        return maxInnings;
    }

    public void setMaxInnings(Integer maxInnings) {
        this.maxInnings = maxInnings;
    }

    public Integer getInningMercyRule() {
        return inningMercyRule;
    }

    public void setInningMercyRule(Integer inningMercyRule) {
        this.inningMercyRule = inningMercyRule;
    }

    public Integer getGameMercyRule() {
        return gameMercyRule;
    }

    public void setGameMercyRule(Integer gameMercyRule) {
        this.gameMercyRule = gameMercyRule;
    }

    public Boolean getAllowTiedExtraInnings() {
        return allowTiedExtraInnings;
    }

    public void setAllowTiedExtraInnings(Boolean allowTiedExtraInnings) {
        this.allowTiedExtraInnings = allowTiedExtraInnings;
    }

    public Boolean getIgnoreInningMercyRuleInFinalInning() {
        return ignoreInningMercyRuleInFinalInning;
    }

    public void setIgnoreInningMercyRuleInFinalInning(Boolean ignoreInningMercyRuleInFinalInning) {
        this.ignoreInningMercyRuleInFinalInning = ignoreInningMercyRuleInFinalInning;
    }

    public Integer getVersion() {
        return version;
    }

    public void setVersion(Integer version) {
        this.version = version;
    }
}
