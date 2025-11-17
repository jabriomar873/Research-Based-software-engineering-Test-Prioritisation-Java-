package de.uni_passau.fim.se2.se.test_prioritisation.stopping_conditions;

/**
 * Stopping condition that stops the search after a specified number of fitness evaluations.
 */
public class MaxFitnessEvaluations implements StoppingCondition {

    public MaxFitnessEvaluations(final int maxFitnessEvaluations) {
        if (maxFitnessEvaluations <= 0) {
            throw new IllegalArgumentException("maxFitnessEvaluations must be positive");
        }
        this.max = maxFitnessEvaluations;
    }

    @Override
    public void notifySearchStarted() {
        this.count = 0;
    }

    @Override
    public void notifyFitnessEvaluation() {
        this.count++;
    }

    @Override
    public boolean searchMustStop() {
        return count >= max;
    }

    @Override
    public double getProgress() {
        return Math.min(1.0, (double) count / (double) max);
    }

    private final int max;
    private int count = 0;
}
