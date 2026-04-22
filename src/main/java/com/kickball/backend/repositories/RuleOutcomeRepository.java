package com.kickball.backend.repositories;

import com.kickball.backend.entities.RuleOutcome;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RuleOutcomeRepository extends JpaRepository<RuleOutcome, Long> {
     RuleOutcome findByRuleId(Long ruleId);
     RuleOutcome findByOutcome(String outcome);
}
