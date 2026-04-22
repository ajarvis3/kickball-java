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
}
