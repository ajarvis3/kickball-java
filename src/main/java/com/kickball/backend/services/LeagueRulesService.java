package com.kickball.backend.services;

import com.kickball.backend.domain.LeagueRulesDTO;
import com.kickball.backend.entities.League;
import com.kickball.backend.entities.LeagueRules;
import com.kickball.backend.repositories.LeagueRepository;
import com.kickball.backend.repositories.LeagueRulesRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LeagueRulesService {

    private final LeagueRulesRepository leagueRulesRepository;
    private final LeagueRepository leagueRepository;

    public LeagueRulesService(LeagueRulesRepository leagueRulesRepository, LeagueRepository leagueRepository) {
        this.leagueRulesRepository = leagueRulesRepository;
        this.leagueRepository = leagueRepository;
    }

    public List<LeagueRules> getAllLeagueRules() {
        return leagueRulesRepository.findAll();
    }

    public LeagueRules getLeagueRulesById(Long id) {
        return ServiceSupport.requireEntity(leagueRulesRepository, id, "LeagueRules");
    }

    public LeagueRules createLeagueRules(LeagueRulesDTO leagueRulesDTO) {
        LeagueRules leagueRules = new LeagueRules();
        applyChanges(leagueRules, leagueRulesDTO);
        return leagueRulesRepository.save(leagueRules);
    }

    public LeagueRules updateLeagueRules(Long id, LeagueRulesDTO leagueRulesDTO) {
        LeagueRules leagueRules = getLeagueRulesById(id);
        applyChanges(leagueRules, leagueRulesDTO);
        return leagueRulesRepository.save(leagueRules);
    }

    public void deleteLeagueRules(Long id) {
        leagueRulesRepository.delete(getLeagueRulesById(id));
    }

    private void applyChanges(LeagueRules leagueRules, LeagueRulesDTO leagueRulesDTO) {
        League league = leagueRulesDTO.getLeagueId() == null
                ? null
                : ServiceSupport.requireEntity(leagueRepository, leagueRulesDTO.getLeagueId(), "League");
        leagueRules.setLeague(league);
        leagueRules.setCountTypes(leagueRulesDTO.getCountTypes());
        leagueRules.setOutsPerInning(leagueRulesDTO.getOutsPerInning());
        leagueRules.setMaxInnings(leagueRulesDTO.getMaxInnings());
        leagueRules.setInningMercyRule(leagueRulesDTO.getInningMercyRule());
        leagueRules.setGameMercyRule(leagueRulesDTO.getGameMercyRule());
        leagueRules.setAllowTiedExtraInnings(leagueRulesDTO.getAllowTiedExtraInnings());
        leagueRules.setIgnoreInningMercyRuleInFinalInning(leagueRulesDTO.getIgnoreInningMercyRuleInFinalInning());
        leagueRules.setVersion(leagueRulesDTO.getVersion());
    }
}
