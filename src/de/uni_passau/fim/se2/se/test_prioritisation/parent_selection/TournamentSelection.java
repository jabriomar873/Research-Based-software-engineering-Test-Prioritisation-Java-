package de.uni_passau.fim.se2.se.test_prioritisation.parent_selection;

import de.uni_passau.fim.se2.se.test_prioritisation.encodings.TestOrder;
import de.uni_passau.fim.se2.se.test_prioritisation.fitness_functions.APLC;

import java.util.*;

public class TournamentSelection implements ParentSelection<TestOrder> {

    /**
     * A common default value for the size of the tournament.
     */
    private final static int DEFAULT_TOURNAMENT_SIZE = 5;

    private final int tournamentSize;
    private final APLC fitnessFunction;
    private final Random random;

    /**
     * Creates a new tournament selection operator.
     *
     * @param tournamentSize  the size of the tournament
     * @param fitnessFunction the fitness function used to rank the test orders
     * @throws NullPointerException if any of the arguments is {@code null}
     */
    public TournamentSelection(int tournamentSize, APLC fitnessFunction, Random random) {
        if (fitnessFunction == null || random == null) {
            throw new NullPointerException("Arguments must not be null");
        }
        if (tournamentSize <= 0) {
            throw new IllegalArgumentException("tournamentSize must be positive");
        }
        this.tournamentSize = tournamentSize;
        this.fitnessFunction = fitnessFunction;
        this.random = random;
    }

    /**
     * Creates a new tournament selection operator with a default tournament size.
     *
     * @param fitnessFunction the fitness function used to rank the test orders
     * @throws NullPointerException if any of the arguments is {@code null}
     */
    public TournamentSelection(APLC fitnessFunction, Random random) {
        this(DEFAULT_TOURNAMENT_SIZE, fitnessFunction, random);
    }

    /**
     * Selects a single parent from a population to be evolved in the current generation of an evolutionary algorithm
     * using the tournament selection strategy.
     *
     * @param population the population from which to select parents
     * @return the selected parent
     */
    @Override
    public TestOrder selectParent(List<TestOrder> population) {
        if (population == null || population.isEmpty()) {
            throw new IllegalArgumentException("population must not be null or empty");
        }
        final int popSize = population.size();
        if (tournamentSize > popSize) {
            throw new IllegalArgumentException("Tournament size cannot be larger than population size");
        }
        final int k = tournamentSize;

        TestOrder best = null;
        double bestFitness = Double.NEGATIVE_INFINITY;

        // sample without replacement
        final List<Integer> indices = new ArrayList<>();
        for (int i = 0; i < popSize; i++) indices.add(i);
        Collections.shuffle(indices, random);

        for (int i = 0; i < k; i++) {
            TestOrder candidate = population.get(indices.get(i));
            double fit = fitnessFunction.maximise(candidate);
            if (fit > bestFitness || best == null) {
                best = candidate;
                bestFitness = fit;
            }
        }
        return best;
    }
}
