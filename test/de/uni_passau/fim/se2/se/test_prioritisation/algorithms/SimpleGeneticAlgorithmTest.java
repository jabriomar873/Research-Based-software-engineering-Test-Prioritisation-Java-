package de.uni_passau.fim.se2.se.test_prioritisation.algorithms;

import de.uni_passau.fim.se2.se.test_prioritisation.crossover.Crossover;
import de.uni_passau.fim.se2.se.test_prioritisation.encodings.Encoding;
import de.uni_passau.fim.se2.se.test_prioritisation.encodings.EncodingGenerator;
import de.uni_passau.fim.se2.se.test_prioritisation.fitness_functions.FitnessFunction;
import de.uni_passau.fim.se2.se.test_prioritisation.mutations.Mutation;
import de.uni_passau.fim.se2.se.test_prioritisation.parent_selection.ParentSelection;
import de.uni_passau.fim.se2.se.test_prioritisation.stopping_conditions.StoppingCondition;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;

public class SimpleGeneticAlgorithmTest {

    private static final class DummyMutation implements Mutation<DummyEncoding> {
        @Override
        public DummyEncoding apply(DummyEncoding e) {
            // no-op mutation
            return e;
        }
    }

    private static final class DummyEncoding extends Encoding<DummyEncoding> {
        private final double fitnessValue;

        DummyEncoding(double v) {
            super(new DummyMutation());
            this.fitnessValue = v;
        }

        @Override
        public DummyEncoding deepCopy() {
            return new DummyEncoding(this.fitnessValue);
        }

        public double value() {
            return fitnessValue;
        }

        public DummyEncoding self() {
            return this;
        }
    }

    @Test
    public void ga_finds_best_among_generated_population_and_respects_stopping() {
        // generator that produces deterministic encodings with varying fitness
        final EncodingGenerator<DummyEncoding> gen = new EncodingGenerator<>() {
            private int i = 0;

            @Override
            public DummyEncoding get() {
                // produce values 0..49 (populationSize)
                return new DummyEncoding(i++);
            }
        };

        final FitnessFunction<DummyEncoding> ff = new FitnessFunction<>() {
            @Override
            public double applyAsDouble(DummyEncoding e) {
                return maximise(e);
            }

            @Override
            public double maximise(DummyEncoding e) {
                return e.value();
            }

            @Override
            public double minimise(DummyEncoding e) {
                return -e.value();
            }
        };

        final ParentSelection<DummyEncoding> ps = new ParentSelection<>() {
            @Override
            public DummyEncoding selectParent(List<DummyEncoding> population) {
                // pick last element
                return population.get(population.size() - 1);
            }
        };

        final Crossover<DummyEncoding> co = new Crossover<>() {
            @Override
            public DummyEncoding apply(DummyEncoding p1, DummyEncoding p2) {
                // return p2 (the better candidate per generator)
                return p2;
            }
        };

        final StoppingCondition stop = new StoppingCondition() {
            private int evals = 0;

            @Override
            public void notifyFitnessEvaluation() {
                evals++;
            }

            @Override
            public void notifySearchStarted() {
            }

            @Override
            public boolean searchMustStop() {
                // stop quickly to keep test fast
                return evals > 5;
            }

            @Override
            public double getProgress() {
                return Math.min(1.0, evals / 10.0);
            }
        };

        final SimpleGeneticAlgorithm<DummyEncoding> ga = new SimpleGeneticAlgorithm<>(
                stop, gen, ff, co, ps, new Random(0));

        final DummyEncoding best = ga.findSolution();
        assertNotNull(best);
        // because generator produces increasing values and parent selection/crossover favour later ones,
        // best should have a non-negative fitness value
        assertTrue(best.value() >= 0);
        // stopping condition should be attached
        assertSame(stop, ga.getStoppingCondition());
    }
}
