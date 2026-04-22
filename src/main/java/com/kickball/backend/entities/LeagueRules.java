package com.kickball.backend.entities;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "league_rules")
public class LeagueRules {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "league_id")
    private League league;

    @Transient
    private List<Game> games;

    @ElementCollection
    @CollectionTable(
            name = "rules_count",
            joinColumns = @JoinColumn(name = "leaguerules_id")
    )
    private List<String> countTypes;

    @OneToMany(
            mappedBy = "leagueRules",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private List<RuleOutcome> ruleOutcomes;

    // The below will need to be overridable by the umpire at game time
    // for exceptional cases
    private Integer maxInnings;

    private Integer inningMercyRule;

    private Integer gameMercyRule;

    private Integer version;

    public LeagueRules() {
        this.games = new ArrayList<>();
        this.countTypes = new ArrayList<>(List.of("Balls", "Strikes"));
        this.ruleOutcomes = new ArrayList<>(); // nothing advances automatically
    }

    public LeagueRules(League league) {
        this();
        this.league = league;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public League getLeague() {
        return league;
    }

    public Long getLeagueId() {
        return league != null ? league.getId() : null;
    }

    public void setLeague(League league) {
        this.league = league;
    }

    public List<Game> getGames() {
        return games;
    }

    public void setGames(List<Game> games) {
        this.games = games;
    }

    public List<String> getCountTypes() {
        return countTypes;
    }

    public void setCountTypes(List<String> countTypes) {
        this.countTypes = countTypes;
    }

    public List<RuleOutcome> getRuleOutcomes() {
        return ruleOutcomes;
    }

    public void setRuleOutcomes(List<RuleOutcome> ruleOutcomes) {
        this.ruleOutcomes = ruleOutcomes;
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

    public Integer getVersion() {
        return version;
    }

    public void setVersion(Integer version) {
        this.version = version;
    }
}
