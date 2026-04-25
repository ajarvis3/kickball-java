package com.kickball.backend.services;

import com.kickball.backend.entities.AtBats;
import com.kickball.backend.entities.Game;
import com.kickball.backend.entities.LeagueRules;
import com.kickball.backend.entities.RuleOutcome;
import com.kickball.backend.repositories.GameRepository;
import com.kickball.backend.repositories.LeagueRulesRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;

@Service
public class GameStateService {

    private static final String TOP = "TOP";
    private static final String BOTTOM = "BOTTOM";

    private final GameRepository gameRepository;
    private final LeagueRulesRepository leagueRulesRepository;

    public GameStateService(GameRepository gameRepository, LeagueRulesRepository leagueRulesRepository) {
        this.gameRepository = gameRepository;
        this.leagueRulesRepository = leagueRulesRepository;
    }

    /**
     * Rebuilds the full derived game state by replaying every recorded at-bat in order.
     *
     * This replay-first approach is what allows an umpire to go back and edit or delete an
     * at-bat that already had an outcome. The write path in {@code AtBatsService} saves the
     * corrected at-bat, then calls this method so score, inning state, runners, and completion
     * flags are recalculated from the full history instead of trying to "undo" state in place.
     */
    @Transactional
    public Game rebuildGameState(Long gameId) {
        Game game = ServiceSupport.requireEntity(gameRepository, gameId, "Game");
        LeagueRules leagueRules = resolveLeagueRules(game);

        // All state below can be derived from the at-bat history, so start from a clean slate.
        resetDerivedState(game);

        List<AtBats> orderedAtBats = game.getAtbats().stream()
                .sorted(Comparator.comparing(AtBats::getId, Comparator.nullsLast(Long::compareTo)))
                .toList();

        for (AtBats atBat : orderedAtBats) {
            if (Boolean.TRUE.equals(game.getCompleted())) {
                break;
            }

            // An at-bat can be resolved either from explicit umpire-entered values or from a
            // count-based rule match such as a walk or strikeout.
            AppliedAtBat appliedAtBat = resolveAppliedAtBat(atBat, leagueRules);

            if (!appliedAtBat.endsPlateAppearance()) {
                continue;
            }

            // Runner movement is applied before the run cap. If the inning cap truncates runs,
            // the scoring is limited even if more runners would otherwise have crossed home.
            int scoredRuns = advanceRunners(game, atBat.getPlayerId(), appliedAtBat.bases());
            scoredRuns = applyInningRunCap(game, leagueRules, scoredRuns);
            atBat.setOutcome(appliedAtBat.outcomeName());
            atBat.setOuts(appliedAtBat.outs());
            atBat.setBases(appliedAtBat.bases());
            atBat.setRbis(scoredRuns);

            applyRuns(game, scoredRuns);
            game.setCurrentOuts(game.getCurrentOuts() + appliedAtBat.outs());

            Integer inningMercyRule = leagueRules != null ? leagueRules.getInningMercyRule() : null;
            // The inning mercy rule is treated as a hard cap on runs for the half-inning.
            if (inningMercyRule != null && inningMercyRule > 0 && currentHalfInningRuns(game) >= inningMercyRule) {
                endHalfInning(game);
            } else if (game.getCurrentOuts() >= outsPerInning(leagueRules)) {
                endHalfInning(game);
            }

            evaluateGameCompletion(game, leagueRules);
        }

        return gameRepository.save(game);
    }

    private LeagueRules resolveLeagueRules(Game game) {
        if (game.getSeason() == null || game.getSeason().getLeague() == null) {
            return null;
        }

        return leagueRulesRepository.findTopByLeagueIdOrderByVersionDesc(game.getSeason().getLeague().getId());
    }

    private void resetDerivedState(Game game) {
        game.setHomeScore(0);
        game.setAwayScore(0);
        game.setCurrentInning(1);
        game.setInningHalf(TOP);
        game.setCurrentOuts(0);
        game.setCompleted(false);
        game.setCompletionReason("");
        game.setHomeRunsByInning(new ArrayList<>());
        game.setAwayRunsByInning(new ArrayList<>());
        game.setBaseRunnerPlayerIds(new ArrayList<>(Arrays.asList(null, null, null)));
    }

    private AppliedAtBat resolveAppliedAtBat(AtBats atBat, LeagueRules leagueRules) {
        // Prefer league-defined outcomes so count thresholds can drive automatic plate-appearance
        // endings. If no rule matches, fall back to the explicit at-bat fields supplied by the umpire.
        RuleOutcome matchingRule = findMatchingRuleOutcome(atBat, leagueRules);
        if (matchingRule != null) {
            return new AppliedAtBat(
                    matchingRule.getOutcomeName(),
                    defaultInteger(matchingRule.getOuts()),
                    defaultInteger(matchingRule.getBases())
            );
        }

        return new AppliedAtBat(
                atBat.getOutcome(),
                defaultInteger(atBat.getOuts()),
                defaultInteger(atBat.getBases())
        );
    }

    private RuleOutcome findMatchingRuleOutcome(AtBats atBat, LeagueRules leagueRules) {
        if (leagueRules == null || leagueRules.getRuleOutcomes() == null) {
            return null;
        }

        // If the umpire already picked a named outcome, honor that first before trying to infer one
        // from the count.
        if (atBat.getOutcome() != null && !atBat.getOutcome().isBlank()) {
            return leagueRules.getRuleOutcomes().stream()
                    .filter(ruleOutcome -> atBat.getOutcome().equalsIgnoreCase(ruleOutcome.getOutcomeName()))
                    .findFirst()
                    .orElse(null);
        }

        List<Integer> count = atBat.getCount();
        if (count == null || count.isEmpty()) {
            return null;
        }

        return leagueRules.getRuleOutcomes().stream()
                .filter(ruleOutcome -> matchesCount(ruleOutcome.getCount(), count))
                .findFirst()
                .orElse(null);
    }

    private boolean matchesCount(List<Integer> ruleCount, List<Integer> atBatCount) {
        if (ruleCount == null || atBatCount == null || ruleCount.size() != atBatCount.size()) {
            return false;
        }

        for (int i = 0; i < ruleCount.size(); i++) {
            Integer expected = ruleCount.get(i);
            Integer actual = atBatCount.get(i);
            if (expected != null && expected >= 0 && !Objects.equals(expected, actual)) {
                return false;
            }
        }

        return true;
    }

    private int advanceRunners(Game game, Long batterPlayerId, int basesAdvanced) {
        if (basesAdvanced <= 0) {
            return 0;
        }

        // Base runners are stored as [first, second, third]. Replay always rewrites that snapshot
        // after each plate appearance.
        List<Long> runners = new ArrayList<>(normalizeBaseRunnerIds(game.getBaseRunnerPlayerIds()));
        List<Long> nextRunners = new ArrayList<>(Arrays.asList(null, null, null));
        int runs = 0;

        // Move existing runners from third backward so we do not overwrite destinations.
        for (int baseIndex = 2; baseIndex >= 0; baseIndex--) {
            Long runner = runners.get(baseIndex);
            if (runner == null) {
                continue;
            }

            int destination = baseIndex + 1 + basesAdvanced;
            if (destination > 3) {
                runs++;
            } else {
                nextRunners.set(destination - 1, runner);
            }
        }

        int batterDestination = basesAdvanced;
        if (batterDestination > 3) {
            runs++;
        } else {
            nextRunners.set(batterDestination - 1, batterPlayerId);
        }

        game.setBaseRunnerPlayerIds(nextRunners);
        return runs;
    }

    private List<Long> normalizeBaseRunnerIds(List<Long> baseRunnerPlayerIds) {
        List<Long> runners = baseRunnerPlayerIds == null ? new ArrayList<>() : new ArrayList<>(baseRunnerPlayerIds);
        while (runners.size() < 3) {
            runners.add(null);
        }
        if (runners.size() > 3) {
            runners = new ArrayList<>(runners.subList(0, 3));
        }
        return runners;
    }

    private void applyRuns(Game game, int scoredRuns) {
        if (scoredRuns <= 0) {
            ensureInningBucket(game);
            return;
        }

        ensureInningBucket(game);

        if (TOP.equals(game.getInningHalf())) {
            game.setAwayScore(game.getAwayScore() + scoredRuns);
            int index = game.getCurrentInning() - 1;
            game.getAwayRunsByInning().set(index, game.getAwayRunsByInning().get(index) + scoredRuns);
        } else {
            game.setHomeScore(game.getHomeScore() + scoredRuns);
            int index = game.getCurrentInning() - 1;
            game.getHomeRunsByInning().set(index, game.getHomeRunsByInning().get(index) + scoredRuns);
        }
    }

    private int applyInningRunCap(Game game, LeagueRules leagueRules, int scoredRuns) {
        if (scoredRuns <= 0 || leagueRules == null || leagueRules.getInningMercyRule() == null) {
            return scoredRuns;
        }

        if (shouldIgnoreInningRunCap(game, leagueRules)) {
            return scoredRuns;
        }

        // The inning mercy rule is a cap, not just a stop condition. A half-inning at 4 runs with
        // a cap of 5 can only score 1 more run from the current plate appearance.
        int inningRunCap = leagueRules.getInningMercyRule();
        if (inningRunCap <= 0) {
            return scoredRuns;
        }

        int remainingRuns = inningRunCap - currentHalfInningRuns(game);
        if (remainingRuns <= 0) {
            return 0;
        }

        return Math.min(scoredRuns, remainingRuns);
    }

    private boolean shouldIgnoreInningRunCap(Game game, LeagueRules leagueRules) {
        if (!Boolean.TRUE.equals(leagueRules.getIgnoreInningMercyRuleInFinalInning())) {
            return false;
        }

        Integer maxInnings = leagueRules.getMaxInnings();
        if (maxInnings == null || maxInnings <= 0) {
            return false;
        }

        if (game.getCurrentInning() > maxInnings) {
            return true;
        }

        return game.getCurrentInning().equals(maxInnings)
                && (!TOP.equals(game.getInningHalf()) || Objects.equals(game.getHomeScore(), game.getAwayScore()));
    }

    private int currentHalfInningRuns(Game game) {
        ensureInningBucket(game);
        int index = game.getCurrentInning() - 1;
        return TOP.equals(game.getInningHalf())
                ? game.getAwayRunsByInning().get(index)
                : game.getHomeRunsByInning().get(index);
    }

    private void ensureInningBucket(Game game) {
        int requiredSize = Math.max(1, game.getCurrentInning());
        while (game.getHomeRunsByInning().size() < requiredSize) {
            game.getHomeRunsByInning().add(0);
        }
        while (game.getAwayRunsByInning().size() < requiredSize) {
            game.getAwayRunsByInning().add(0);
        }
    }

    private void endHalfInning(Game game) {
        // Ending a half-inning always clears the bases and rotates the batting side.
        game.setCurrentOuts(0);
        game.setBaseRunnerPlayerIds(new ArrayList<>(Arrays.asList(null, null, null)));

        if (TOP.equals(game.getInningHalf())) {
            game.setInningHalf(BOTTOM);
        } else {
            game.setInningHalf(TOP);
            game.setCurrentInning(game.getCurrentInning() + 1);
        }
    }

    private void evaluateGameCompletion(Game game, LeagueRules leagueRules) {
        if (leagueRules == null) {
            return;
        }

        // The umpire can suppress mercy or max-inning completion by setting the game-level
        // override flags, for example to continue a tied game beyond regulation.
        if (!Boolean.TRUE.equals(game.getIgnoreMercyRule())) {
            Integer gameMercyRule = leagueRules.getGameMercyRule();
            if (gameMercyRule != null
                    && gameMercyRule > 0
                    && TOP.equals(game.getInningHalf())
                    && game.getCurrentInning() > 1
                    && Math.abs(game.getHomeScore() - game.getAwayScore()) >= gameMercyRule) {
                game.setCompleted(true);
                game.setCompletionReason("Game mercy rule reached");
                return;
            }
        }

        if (Boolean.TRUE.equals(game.getIgnoreMaxInnings())) {
            return;
        }

        Integer maxInnings = leagueRules.getMaxInnings();
        if (maxInnings == null || maxInnings <= 0) {
            return;
        }

        if (TOP.equals(game.getInningHalf())
                && game.getCurrentInning() > maxInnings
                && !Objects.equals(game.getHomeScore(), game.getAwayScore())) {
            game.setCompleted(true);
            game.setCompletionReason("Max innings reached");
            return;
        }

        if (BOTTOM.equals(game.getInningHalf())
                && game.getCurrentInning() >= maxInnings
                && game.getHomeScore() > game.getAwayScore()) {
            game.setCompleted(true);
            game.setCompletionReason("Home team leads after regulation");
            return;
        }

        if (TOP.equals(game.getInningHalf())
                && game.getCurrentInning() > maxInnings
                && Objects.equals(game.getHomeScore(), game.getAwayScore())
                && !Boolean.TRUE.equals(leagueRules.getAllowTiedExtraInnings())) {
            game.setCompleted(true);
            game.setCompletionReason("Game tied after max innings");
        }
    }

    private int outsPerInning(LeagueRules leagueRules) {
        if (leagueRules == null || leagueRules.getOutsPerInning() == null || leagueRules.getOutsPerInning() <= 0) {
            return 3;
        }
        return leagueRules.getOutsPerInning();
    }

    private int defaultInteger(Integer value) {
        return value == null ? 0 : value;
    }

    private record AppliedAtBat(String outcomeName, int outs, int bases) {
        private boolean endsPlateAppearance() {
            return (outcomeName != null && !outcomeName.isBlank()) || outs > 0 || bases > 0;
        }
    }
}
