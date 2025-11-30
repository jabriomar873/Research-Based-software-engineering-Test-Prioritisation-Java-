package de.uni_passau.fim.se2.se.test_prioritisation.algorithms;

import de.uni_passau.fim.se2.se.test_prioritisation.encodings.Encoding;
import de.uni_passau.fim.se2.se.test_prioritisation.encodings.EncodingGenerator;
import de.uni_passau.fim.se2.se.test_prioritisation.fitness_functions.FitnessFunction;
import de.uni_passau.fim.se2.se.test_prioritisation.mutations.Mutation;
import de.uni_passau.fim.se2.se.test_prioritisation.stopping_conditions.StoppingCondition;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.Random;
import java.util.concurrent.atomic.AtomicInteger;

public class SimulatedAnnealingBranchTest {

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
    public void simulatedAnnealingRuns() {
        final class Mut implements Mutation<MinimalEncoding> {
            @Override
            public MinimalEncoding apply(final MinimalEncoding encoding) {
                // small perturbation
                return new MinimalEncoding(this, encoding.getValue() + 1);
            }
        }
        final Mutation<MinimalEncoding> mut = new Mut();

        final AtomicInteger seedCounter = new AtomicInteger(0);
        final EncodingGenerator<MinimalEncoding> gen = () -> new MinimalEncoding(mut, seedCounter.getAndIncrement());

        final FitnessFunction<MinimalEncoding> energy = new FitnessFunction<>() {
            @Override
            public double applyAsDouble(final MinimalEncoding encoding) {
                return minimise(encoding);
            }

            @Override
            public double maximise(final MinimalEncoding encoding) {
                return -minimise(encoding);
            }

            @Override
            public double minimise(final MinimalEncoding encoding) {
                // lower is better
                return encoding.getValue();
            }
        };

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
                return evals > 80; // small budget
            }

            @Override
            public double getProgress() {
                return Math.min(1.0, evals / 80.0);
            }
        };

        final SimulatedAnnealing<MinimalEncoding> sa = new SimulatedAnnealing<>(sc, gen, energy, 3, new Random(1));
        final MinimalEncoding found = sa.findSolution();
        Assertions.assertNotNull(found);
    }
}
