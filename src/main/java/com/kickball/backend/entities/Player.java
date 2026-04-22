package com.kickball.backend.entities;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "players")
public class Player {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @ManyToOne
    @JoinColumn(name = "team_id")
    private Team team;

    @OneToMany(
            mappedBy = "player",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private List<AtBats> atBats;

    public Player() {
        name = "";
        atBats = new ArrayList<>();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Team getTeam() {
        return team;
    }

    public Long getTeamId() {
        return team != null ? team.getId() : null;
    }

    public void setTeam(Team team) {
        this.team = team;
    }

    public List<AtBats> getAtBats() {
        return atBats;
    }

    public void setAtBats(List<AtBats> atBats) {
        this.atBats = atBats;
    }
}
