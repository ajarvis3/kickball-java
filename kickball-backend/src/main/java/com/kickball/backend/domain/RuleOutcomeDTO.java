package com.kickball.backend.domain;

import java.util.List;

public class RuleOutcomeDTO {
    private Long id;
    private Long leagueRulesId;
    private String outcomeName;
    private List<Integer> count;
    private Integer outs;
    private Integer bases;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getLeagueRulesId() {
        return leagueRulesId;
    }

    public void setLeagueRulesId(Long leagueRulesId) {
        this.leagueRulesId = leagueRulesId;
    }

    public String getOutcomeName() {
        return outcomeName;
    }

    public void setOutcomeName(String outcomeName) {
        this.outcomeName = outcomeName;
    }

    public List<Integer> getCount() {
        return count;
    }

    public void setCount(List<Integer> count) {
        this.count = count;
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