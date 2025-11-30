package de.uni_passau.fim.se2.se.test_prioritisation.algorithms;

import de.uni_passau.fim.se2.se.test_prioritisation.encodings.EncodingGenerator;
import de.uni_passau.fim.se2.se.test_prioritisation.fitness_functions.FitnessFunction;
import de.uni_passau.fim.se2.se.test_prioritisation.mutations.Mutation;
import org.junit.jupiter.api.Test;

import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertThrows;

public class SimulatedAnnealingConstructorTest {

    @Test
    public void nullAndInvalidArgsThrow() {
        // create minimal encoding type
        final class D extends de.uni_passau.fim.se2.se.test_prioritisation.encodings.Encoding<D> {
            D(final de.uni_passau.fim.se2.se.test_prioritisation.mutations.Mutation<D> m) { super(m); }
            D(final D other) { super(other); }
            @Override public D deepCopy() { return new D(this); }
            @Override public D self() { return this; }
        }

        final de.uni_passau.fim.se2.se.test_prioritisation.mutations.Mutation<D> mut = new de.uni_passau.fim.se2.se.test_prioritisation.mutations.Mutation<>() {
            @Override public D apply(final D d) { return d; }
        };

        final EncodingGenerator<D> gen = () -> new D(mut);
        final FitnessFunction<D> energy = new FitnessFunction<>() {
            @Override public double applyAsDouble(D encoding) { return minimise(encoding); }
            @Override public double maximise(D encoding) { return -minimise(encoding); }
            @Override public double minimise(D encoding) { return 0.0; }
        };

        final de.uni_passau.fim.se2.se.test_prioritisation.stopping_conditions.StoppingCondition scimpl = new de.uni_passau.fim.se2.se.test_prioritisation.stopping_conditions.StoppingCondition() {
            @Override public void notifySearchStarted() {}
            @Override public void notifyFitnessEvaluation() {}
            @Override public boolean searchMustStop() { return true; }
            @Override public double getProgress() { return 1.0; }
        };

        assertThrows(NullPointerException.class, () -> new SimulatedAnnealing<D>(null, gen, energy, 1, new Random(1)));
        assertThrows(NullPointerException.class, () -> new SimulatedAnnealing<D>(scimpl, null, energy, 1, new Random(1)));
        assertThrows(NullPointerException.class, () -> new SimulatedAnnealing<D>(scimpl, gen, null, 1, new Random(1)));
        assertThrows(IllegalArgumentException.class, () -> new SimulatedAnnealing<D>(scimpl, gen, energy, 0, new Random(1)));
    }
}
