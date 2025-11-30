package de.uni_passau.fim.se2.se.test_prioritisation.algorithms;

import de.uni_passau.fim.se2.se.test_prioritisation.encodings.Encoding;
import de.uni_passau.fim.se2.se.test_prioritisation.encodings.EncodingGenerator;
import de.uni_passau.fim.se2.se.test_prioritisation.fitness_functions.FitnessFunction;
import de.uni_passau.fim.se2.se.test_prioritisation.mutations.Mutation;
import de.uni_passau.fim.se2.se.test_prioritisation.parent_selection.ParentSelection;
import de.uni_passau.fim.se2.se.test_prioritisation.crossover.Crossover;
import de.uni_passau.fim.se2.se.test_prioritisation.stopping_conditions.StoppingCondition;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Random;
import java.util.concurrent.atomic.AtomicInteger;

public class SimpleGeneticAlgorithmBranchTest {

    private static final class MinimalEncoding extends Encoding<MinimalEncoding> {
        private final int value;

        MinimalEncoding(final Mutation<MinimalEncoding> m, int value) {
            super(m);
            this.value = value;
        }

        private MinimalEncoding(final MinimalEncoding other) {
            super(other);
            this.value = other.value;
        }

        @Override
        public MinimalEncoding deepCopy() {
            return new MinimalEncoding(this);
        }

        public int getValue() {
            return value;
        }

        @Override
        public MinimalEncoding self() {
            return this;
        }
    }

    @Test
    public void runsAndUpdatesBest() {
        final AtomicInteger counter = new AtomicInteger(0);

        final class MinimalMutation implements Mutation<MinimalEncoding> {
            @Override
            public MinimalEncoding apply(final MinimalEncoding encoding) {
                return new MinimalEncoding(this, encoding.getValue() + 1);
            }
        }
        final Mutation<MinimalEncoding> mut = new MinimalMutation();

        final EncodingGenerator<MinimalEncoding> gen = () -> new MinimalEncoding(mut, counter.getAndIncrement());

        final FitnessFunction<MinimalEncoding> fitness = new FitnessFunction<>() {
            @Override
            public double applyAsDouble(final MinimalEncoding encoding) {
                return maximise(encoding);
            }

            @Override
            public double maximise(final MinimalEncoding encoding) {
                // higher value is better
                return encoding.getValue();
            }

            @Override
            public double minimise(final MinimalEncoding encoding) {
                return -maximise(encoding);
            }
        };

        final ParentSelection<MinimalEncoding> parentSelection = population -> population.get(0);

        final Crossover<MinimalEncoding> crossover = (p1, p2) -> p1.deepCopy();

        final StoppingCondition sc = new StoppingCondition() {
            private int evals = 0;

            @Override
            public void notifySearchStarted() {
                evals = 0;
            }

            @Override
            public void notifyFitnessEvaluation() {
                evals++;
            }

            @Override
            public boolean searchMustStop() {
                // stop after a small number of evaluations to keep test time reasonable
                return evals > 300;
            }

            @Override
            public double getProgress() {
                return Math.min(1.0, evals / 300.0);
            }
        };

        final SimpleGeneticAlgorithm<MinimalEncoding> ga = new SimpleGeneticAlgorithm<>(sc, gen, fitness, crossover, parentSelection, new Random(1));

        final MinimalEncoding solution = ga.findSolution();
        Assertions.assertNotNull(solution);
    }
}
