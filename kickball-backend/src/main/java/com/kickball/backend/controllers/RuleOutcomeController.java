package com.kickball.backend.controllers;

import com.kickball.backend.domain.RuleOutcomeDTO;
import com.kickball.backend.services.RuleOutcomeService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tools.jackson.databind.json.JsonMapper;

import java.util.List;

@RestController
@RequestMapping("/api/rule-outcomes")
public class RuleOutcomeController {

    private final RuleOutcomeService ruleOutcomeService;
    private final JsonMapper jsonMapper;

    public RuleOutcomeController(RuleOutcomeService ruleOutcomeService, JsonMapper jsonMapper) {
        this.ruleOutcomeService = ruleOutcomeService;
        this.jsonMapper = jsonMapper;
    }

    @GetMapping
    public List<RuleOutcomeDTO> getAllRuleOutcomes() {
        return ruleOutcomeService.getAllRuleOutcomes().stream()
                .map((com.kickball.backend.entities.RuleOutcome ruleOutcome) -> jsonMapper.convertValue(ruleOutcome, RuleOutcomeDTO.class))
                .toList();
    }

    @GetMapping("/{id}")
    public RuleOutcomeDTO getRuleOutcome(@PathVariable Long id) {
        return jsonMapper.convertValue(ruleOutcomeService.getRuleOutcomeById(id), RuleOutcomeDTO.class);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public RuleOutcomeDTO createRuleOutcome(@RequestBody RuleOutcomeDTO ruleOutcomeDTO) {
        return jsonMapper.convertValue(ruleOutcomeService.createRuleOutcome(ruleOutcomeDTO), RuleOutcomeDTO.class);
    }

    @PutMapping("/{id}")
    public RuleOutcomeDTO updateRuleOutcome(@PathVariable Long id, @RequestBody RuleOutcomeDTO ruleOutcomeDTO) {
        return jsonMapper.convertValue(ruleOutcomeService.updateRuleOutcome(id, ruleOutcomeDTO), RuleOutcomeDTO.class);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteRuleOutcome(@PathVariable Long id) {
        ruleOutcomeService.deleteRuleOutcome(id);
    }
}
