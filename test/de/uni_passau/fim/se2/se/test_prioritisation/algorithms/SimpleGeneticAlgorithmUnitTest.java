package de.uni_passau.fim.se2.se.test_prioritisation.algorithms;

import de.uni_passau.fim.se2.se.test_prioritisation.crossover.Crossover;
import de.uni_passau.fim.se2.se.test_prioritisation.encodings.TestOrder;
import de.uni_passau.fim.se2.se.test_prioritisation.encodings.TestOrderGenerator;
import de.uni_passau.fim.se2.se.test_prioritisation.fitness_functions.FitnessFunction;
import de.uni_passau.fim.se2.se.test_prioritisation.mutations.ShiftToBeginningMutation;
import de.uni_passau.fim.se2.se.test_prioritisation.parent_selection.ParentSelection;
import de.uni_passau.fim.se2.se.test_prioritisation.stopping_conditions.MaxFitnessEvaluations;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;

public class SimpleGeneticAlgorithmUnitTest {

    static class SeqGenerator implements de.uni_passau.fim.se2.se.test_prioritisation.encodings.EncodingGenerator<TestOrder> {
        private final TestOrder base;
        private int counter = 0;
        public SeqGenerator(int n) {
            int[] pos = new int[n];
            for (int i = 0; i < n; i++) pos[i] = i;
            base = new TestOrder(new ShiftToBeginningMutation(new Random(1)), pos);
        }
        @Override
        public TestOrder get() { counter++; return base.deepCopy(); }
    }

    static class SimpleFitness implements FitnessFunction<TestOrder> {
        @Override
        public double applyAsDouble(TestOrder encoding) { return maximise(encoding); }
        @Override
        public double maximise(TestOrder encoding) { int s=0; for(int v: encoding.getPositions()) s+=v; return s; }
        @Override
        public double minimise(TestOrder encoding) { return 1.0 - maximise(encoding); }
    }

    static class FirstParentSelection implements ParentSelection<TestOrder> {
        @Override
        public TestOrder selectParent(List<TestOrder> population) { return population.get(0); }
    }

    static class IdentityCrossover implements Crossover<TestOrder> {
        @Override
        public TestOrder apply(TestOrder parent1, TestOrder parent2) { return parent1.deepCopy(); }
    }

    @Test
    public void geneticAlgorithmFindsSolution() {
        SeqGenerator gen = new SeqGenerator(3);
        SimpleGeneticAlgorithm<TestOrder> ga = new SimpleGeneticAlgorithm<>(
                new MaxFitnessEvaluations(20),
                gen,
                new SimpleFitness(),
                new IdentityCrossover(),
                new FirstParentSelection(),
                new Random(1)
        );

        TestOrder sol = ga.findSolution();
        assertNotNull(sol);
        assertEquals(3, sol.size());
    }
}
