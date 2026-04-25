package com.kickball.backend.services;

import com.kickball.backend.domain.RuleOutcomeDTO;
import com.kickball.backend.entities.LeagueRules;
import com.kickball.backend.entities.RuleOutcome;
import com.kickball.backend.repositories.LeagueRulesRepository;
import com.kickball.backend.repositories.RuleOutcomeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RuleOutcomeService {

    private final RuleOutcomeRepository ruleOutcomeRepository;
    private final LeagueRulesRepository leagueRulesRepository;

    public RuleOutcomeService(RuleOutcomeRepository ruleOutcomeRepository, LeagueRulesRepository leagueRulesRepository) {
        this.ruleOutcomeRepository = ruleOutcomeRepository;
        this.leagueRulesRepository = leagueRulesRepository;
    }

    public List<RuleOutcome> getAllRuleOutcomes() {
        return ruleOutcomeRepository.findAll();
    }

    public RuleOutcome getRuleOutcomeById(Long id) {
        return ServiceSupport.requireEntity(ruleOutcomeRepository, id, "RuleOutcome");
    }

    public RuleOutcome createRuleOutcome(RuleOutcomeDTO ruleOutcomeDTO) {
        RuleOutcome ruleOutcome = new RuleOutcome();
        applyChanges(ruleOutcome, ruleOutcomeDTO);
        return ruleOutcomeRepository.save(ruleOutcome);
    }

    public RuleOutcome updateRuleOutcome(Long id, RuleOutcomeDTO ruleOutcomeDTO) {
        RuleOutcome ruleOutcome = getRuleOutcomeById(id);
        applyChanges(ruleOutcome, ruleOutcomeDTO);
        return ruleOutcomeRepository.save(ruleOutcome);
    }

    public void deleteRuleOutcome(Long id) {
        ruleOutcomeRepository.delete(getRuleOutcomeById(id));
    }

    private void applyChanges(RuleOutcome ruleOutcome, RuleOutcomeDTO ruleOutcomeDTO) {
        LeagueRules leagueRules = ruleOutcomeDTO.getLeagueRulesId() == null
                ? null
                : ServiceSupport.requireEntity(leagueRulesRepository, ruleOutcomeDTO.getLeagueRulesId(), "LeagueRules");
        ruleOutcome.setLeagueRules(leagueRules);
        ruleOutcome.setOutcomeName(ruleOutcomeDTO.getOutcomeName());
        ruleOutcome.setCount(ruleOutcomeDTO.getCount());
        ruleOutcome.setOuts(ruleOutcomeDTO.getOuts());
        ruleOutcome.setBases(ruleOutcomeDTO.getBases());
    }
}
