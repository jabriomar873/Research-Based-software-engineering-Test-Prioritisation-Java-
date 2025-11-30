package de.uni_passau.fim.se2.se.test_prioritisation.algorithms;

import de.uni_passau.fim.se2.se.test_prioritisation.crossover.Crossover;
import de.uni_passau.fim.se2.se.test_prioritisation.encodings.EncodingGenerator;
import de.uni_passau.fim.se2.se.test_prioritisation.fitness_functions.FitnessFunction;
import de.uni_passau.fim.se2.se.test_prioritisation.parent_selection.ParentSelection;
import de.uni_passau.fim.se2.se.test_prioritisation.stopping_conditions.StoppingCondition;
import org.junit.jupiter.api.Test;

import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertThrows;

public class SimpleGeneticAlgorithmConstructorTest {

    @Test
    public void nullArgumentsThrow() {
        final StoppingCondition sc = null;
        final Random r = null;

        // Create minimal concrete encoding type to satisfy generic bounds
        final class DummyEncoding extends de.uni_passau.fim.se2.se.test_prioritisation.encodings.Encoding<DummyEncoding> {
            DummyEncoding(final de.uni_passau.fim.se2.se.test_prioritisation.mutations.Mutation<DummyEncoding> m) { super(m); }
            DummyEncoding(final DummyEncoding o) { super(o); }
            @Override public DummyEncoding deepCopy() { return new DummyEncoding(this); }
            @Override public DummyEncoding self() { return this; }
        }
        final class DummyMutation implements de.uni_passau.fim.se2.se.test_prioritisation.mutations.Mutation<DummyEncoding> {
            @Override
            public DummyEncoding apply(final DummyEncoding encoding) { return encoding.deepCopy(); }
        }

        final de.uni_passau.fim.se2.se.test_prioritisation.encodings.EncodingGenerator<DummyEncoding> gen = () -> new DummyEncoding(new DummyMutation());
        final de.uni_passau.fim.se2.se.test_prioritisation.fitness_functions.FitnessFunction<DummyEncoding> fit = new de.uni_passau.fim.se2.se.test_prioritisation.fitness_functions.FitnessFunction<>() {
            @Override public double applyAsDouble(DummyEncoding encoding) { return maximise(encoding); }
            @Override public double maximise(DummyEncoding encoding) { return 0.0; }
            @Override public double minimise(DummyEncoding encoding) { return 0.0; }
        };
        final de.uni_passau.fim.se2.se.test_prioritisation.crossover.Crossover<DummyEncoding> co = new de.uni_passau.fim.se2.se.test_prioritisation.crossover.Crossover<>() {
            @Override
            public DummyEncoding apply(final DummyEncoding parent1, final DummyEncoding parent2) {
                return parent1.deepCopy();
            }
        };
        final de.uni_passau.fim.se2.se.test_prioritisation.parent_selection.ParentSelection<DummyEncoding> ps = new de.uni_passau.fim.se2.se.test_prioritisation.parent_selection.ParentSelection<>() {
            @Override public DummyEncoding selectParent(final java.util.List<DummyEncoding> population) { return population.get(0); }
        };

        final de.uni_passau.fim.se2.se.test_prioritisation.stopping_conditions.StoppingCondition scimpl = new de.uni_passau.fim.se2.se.test_prioritisation.stopping_conditions.StoppingCondition() {
            private int c = 0;
            @Override public void notifySearchStarted() { c = 0; }
            @Override public void notifyFitnessEvaluation() { c++; }
            @Override public boolean searchMustStop() { return true; }
            @Override public double getProgress() { return Math.min(1.0, c / 1.0); }
        };

        assertThrows(NullPointerException.class, () -> new SimpleGeneticAlgorithm<DummyEncoding>(null, gen, fit, co, ps, new Random(1)));
        assertThrows(NullPointerException.class, () -> new SimpleGeneticAlgorithm<DummyEncoding>(scimpl, null, fit, co, ps, new Random(1)));
        assertThrows(NullPointerException.class, () -> new SimpleGeneticAlgorithm<DummyEncoding>(scimpl, gen, fit, co, ps, r));
    }
}
