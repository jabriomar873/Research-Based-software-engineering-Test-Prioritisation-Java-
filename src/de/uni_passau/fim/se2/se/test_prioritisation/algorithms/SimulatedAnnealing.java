package de.uni_passau.fim.se2.se.test_prioritisation.algorithms;

import de.uni_passau.fim.se2.se.test_prioritisation.encodings.Encoding;
import de.uni_passau.fim.se2.se.test_prioritisation.encodings.EncodingGenerator;
import de.uni_passau.fim.se2.se.test_prioritisation.fitness_functions.FitnessFunction;
import de.uni_passau.fim.se2.se.test_prioritisation.stopping_conditions.StoppingCondition;

import java.util.Random;


/**
 * Implements the Simulated Annealing algorithm for test order prioritisation based on
 * -----------------------------------------------------------------------------------------
 * Flow chart of the algorithm:
 * Bastien Chopard, Marco Tomassini, "An Introduction to Metaheuristics for Optimization",
 * (Springer), Ch. 4.3, Page 63
 * -----------------------------------------------------------------------------------------
 * Note we've applied a few modifications to add elitism.
 *
 * @param <E> the type of encoding
 */
public final class SimulatedAnnealing<E extends Encoding<E>> implements SearchAlgorithm<E> {

    private final StoppingCondition stoppingCondition;
    private final EncodingGenerator<E> encodingGenerator;
    private final FitnessFunction<E> energy;
    private final int degreesOfFreedom;
    private final Random random;

    /**
     * Constructs a new simulated annealing algorithm.
     *
     * @param stoppingCondition the stopping condition to use
     * @param encodingGenerator the encoding generator to use
     * @param energy            the energy fitness function to use
     * @param degreesOfFreedom  the number of degrees of freedom of the problem, i.e. the number of variables that define a solution
     * @param random            the random number generator to use
     */
    public SimulatedAnnealing(
            final StoppingCondition stoppingCondition,
            final EncodingGenerator<E> encodingGenerator,
            final FitnessFunction<E> energy,
            final int degreesOfFreedom,
            final Random random) {
        if (stoppingCondition == null || encodingGenerator == null || energy == null || random == null) {
            throw new NullPointerException("Arguments must not be null");
        }
        if (degreesOfFreedom <= 0) {
            throw new IllegalArgumentException("degreesOfFreedom must be positive");
        }
        this.stoppingCondition = stoppingCondition;
        this.encodingGenerator = encodingGenerator;
        this.energy = energy;
        this.degreesOfFreedom = degreesOfFreedom;
        this.random = random;
    }

    /**
     * Performs the Simulated Annealing algorithm to search for an optimal solution of the encoded problem.
     * Since Simulated Annealing is designed as a minimisation algorithm, optimal solutions are characterized by a minimal energy value.
     */
    @Override
    public E findSolution() {
        stoppingCondition.notifySearchStarted();

        // initial solution
        E current = encodingGenerator.get();
        double currentEnergy = energy.minimise(current);
        stoppingCondition.notifyFitnessEvaluation();
        E best = current;
        double bestEnergy = currentEnergy;

        // Estimate initial temperature tau0 via random walk over degreesOfFreedom iterations
        double avgDelta = 0.0;
        double prevE = currentEnergy;
        for (int i = 0; i < degreesOfFreedom && !stoppingCondition.searchMustStop(); i++) {
            E neighbor = current.deepCopy().mutate();
            double e = energy.minimise(neighbor);
            stoppingCondition.notifyFitnessEvaluation();
            avgDelta += Math.abs(e - prevE);
            prevE = e;
            current = neighbor;
            currentEnergy = e;
            if (currentEnergy < bestEnergy) {
                best = current;
                bestEnergy = currentEnergy;
            }
        }
        if (degreesOfFreedom > 0) avgDelta /= degreesOfFreedom;

        double p0 = 0.5;
        double tau = 1.0;
        if (avgDelta > 0) {
            tau = -avgDelta / Math.log(p0);
            if (tau <= 0) tau = 1.0;
        }

        final int Naccept = 12 * degreesOfFreedom;
        final int maxTrials = 100 * degreesOfFreedom;

        // Main annealing loop
        while (!stoppingCondition.searchMustStop()) {
            int accepted = 0;
            int trials = 0;
            while (accepted < Naccept && trials < maxTrials && !stoppingCondition.searchMustStop()) {
                E candidate = current.deepCopy().mutate();
                double candEnergy = energy.minimise(candidate);
                stoppingCondition.notifyFitnessEvaluation();

                double delta = candEnergy - currentEnergy;
                boolean accept = false;
                if (delta <= 0) {
                    accept = true;
                } else {
                    double prob = Math.exp(-delta / tau);
                    if (random.nextDouble() < prob) accept = true;
                }

                if (accept) {
                    current = candidate;
                    currentEnergy = candEnergy;
                    accepted++;
                    if (currentEnergy < bestEnergy) {
                        best = current;
                        bestEnergy = currentEnergy;
                    }
                }
                trials++;
            }
            // geometric cooling
            tau = 0.9 * tau;
        }

        return best;
    }

    @Override
    public StoppingCondition getStoppingCondition() {
        return stoppingCondition;
    }
}
