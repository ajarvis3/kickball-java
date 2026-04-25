package com.kickball.backend.services;

import com.kickball.backend.domain.TeamDTO;
import com.kickball.backend.entities.League;
import com.kickball.backend.entities.Team;
import com.kickball.backend.repositories.LeagueRepository;
import com.kickball.backend.repositories.TeamRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TeamService {

    private final TeamRepository teamRepository;
    private final LeagueRepository leagueRepository;

    public TeamService(TeamRepository teamRepository, LeagueRepository leagueRepository) {
        this.teamRepository = teamRepository;
        this.leagueRepository = leagueRepository;
    }

    public List<Team> getAllTeams() {
        return teamRepository.findAll();
    }

    public Team getTeamById(Long id) {
        return ServiceSupport.requireEntity(teamRepository, id, "Team");
    }

    public Team createTeam(TeamDTO teamDTO) {
        Team team = new Team();
        applyChanges(team, teamDTO);
        return teamRepository.save(team);
    }

    public Team updateTeam(Long id, TeamDTO teamDTO) {
        Team team = getTeamById(id);
        applyChanges(team, teamDTO);
        return teamRepository.save(team);
    }

    public void deleteTeam(Long id) {
        teamRepository.delete(getTeamById(id));
    }

    private void applyChanges(Team team, TeamDTO teamDTO) {
        League league = teamDTO.getLeagueId() == null
                ? null
                : ServiceSupport.requireEntity(leagueRepository, teamDTO.getLeagueId(), "League");
        team.setName(teamDTO.getName());
        team.setLeague(league);
    }
}
