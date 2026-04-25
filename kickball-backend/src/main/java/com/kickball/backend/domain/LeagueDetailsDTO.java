package com.kickball.backend.domain;

import java.util.List;

public class LeagueDetailsDTO extends LeagueDTO {
    private List<TeamDTO> teams;
    private List<LeagueRulesDTO> leagueRules;

    public List<TeamDTO> getTeams() {
        return teams;
    }

    public void setTeams(List<TeamDTO> teams) {
        this.teams = teams;
    }

    public List<LeagueRulesDTO> getLeagueRules() {
        return leagueRules;
    }

    public void setLeagueRules(List<LeagueRulesDTO> leagueRules) {
        this.leagueRules = leagueRules;
    }
}
