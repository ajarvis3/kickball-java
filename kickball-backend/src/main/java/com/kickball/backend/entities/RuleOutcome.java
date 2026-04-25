package com.kickball.backend.entities;

import jakarta.persistence.*;

import java.util.List;


/**
 * Modeled as
 * {
 *     outcomeName: "Force Walk",
 *     count: [4, 0, 0], for [balls, strike, fouls]
 *     out: 0,
 *     bases: 2 advance two bases
 * }
 *
 * {
 *     outcomeName: "Walk",
 *     count: [4, -1, -1], for [balls, strike, fouls]
 *     out: 0,
 *     bases: 1 advance one base
 * }
 *
 * {
 *     outcomeName: "Strikeout",
 *     count: [-1, 3, -1], for [balls, strike, fouls]
 *     out: 1,
 *     bases: 0
 * }
 */

@Entity
@Table(name = "ruleoutcomes")
public class RuleOutcome {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "leaguerules_id")
    private LeagueRules leagueRules;

    private String outcomeName;

    @ElementCollection
    @CollectionTable(
            name = "outcomes_count",
            joinColumns = @JoinColumn(name = "ruleoutcomes_id")
    )
    private List<Integer> count;

    private Integer outs;

    private Integer bases;

    public RuleOutcome() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LeagueRules getLeagueRules() {
        return leagueRules;
    }

    public Long getLeagueRulesId() {
        return leagueRules != null ? leagueRules.getId() : null;
    }

    public void setLeagueRules(LeagueRules leagueRules) {
        this.leagueRules = leagueRules;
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
