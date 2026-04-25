package com.kickball.backend.services;

import com.kickball.backend.domain.LeagueDTO;
import com.kickball.backend.entities.League;
import com.kickball.backend.repositories.LeagueRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LeagueService {

    private final LeagueRepository leagueRepository;

    public LeagueService(LeagueRepository leagueRepository) {
        this.leagueRepository = leagueRepository;
    }

    public List<League> getAllLeagues() {
        return leagueRepository.findAll();
    }

    public League getLeagueById(Long id) {
        return ServiceSupport.requireEntity(leagueRepository, id, "League");
    }

    public League createLeague(LeagueDTO leagueDTO) {
        League league = new League();
        league.setName(leagueDTO.getName());
        return leagueRepository.save(league);
    }

    public League updateLeague(Long id, LeagueDTO leagueDTO) {
        League league = getLeagueById(id);
        league.setName(leagueDTO.getName());
        return leagueRepository.save(league);
    }

    public void deleteLeague(Long id) {
        leagueRepository.delete(getLeagueById(id));
    }
}
