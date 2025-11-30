package de.uni_passau.fim.se2.se.test_prioritisation.algorithms;

import de.uni_passau.fim.se2.se.test_prioritisation.encodings.TestOrder;
import de.uni_passau.fim.se2.se.test_prioritisation.encodings.EncodingGenerator;
import de.uni_passau.fim.se2.se.test_prioritisation.fitness_functions.FitnessFunction;
import de.uni_passau.fim.se2.se.test_prioritisation.mutations.Mutation;
import de.uni_passau.fim.se2.se.test_prioritisation.parent_selection.ParentSelection;
import de.uni_passau.fim.se2.se.test_prioritisation.crossover.Crossover;
import de.uni_passau.fim.se2.se.test_prioritisation.stopping_conditions.MaxFitnessEvaluations;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;

public class AlgorithmsIntegrationTest {

    private static final Mutation<TestOrder> NOOP_MUTATION = encoding -> encoding.deepCopy();

    private static final EncodingGenerator<TestOrder> SIMPLE_GENERATOR = () -> new TestOrder(NOOP_MUTATION, new int[]{0, 1, 2});

    private static final FitnessFunction<TestOrder> SUM_FITNESS = new FitnessFunction<>() {
        @Override
        public double applyAsDouble(TestOrder encoding) {
            final int[] pos = encoding.getPositions();
            int sum = 0;
            for (int v : pos) sum += v;
            return sum;
        }

        @Override
        public double maximise(TestOrder encoding) {
            return applyAsDouble(encoding);
        }

        @Override
        public double minimise(TestOrder encoding) {
            return -applyAsDouble(encoding);
        }
    };

    @Test
    public void simpleGeneticAlgorithmRuns() {
        final MaxFitnessEvaluations stop = new MaxFitnessEvaluations(10);

        final ParentSelection<TestOrder> sel = population -> population.get(0);
        final Crossover<TestOrder> cross = (p1, p2) -> p1.deepCopy();

        final SimpleGeneticAlgorithm<TestOrder> ga = new SimpleGeneticAlgorithm<>(
                stop,
                SIMPLE_GENERATOR,
                SUM_FITNESS,
                cross,
                sel,
                new Random(42)
        );

        final TestOrder best = ga.findSolution();
        assertNotNull(best);
        assertEquals(3, best.size());
    }

    @Test
    public void simulatedAnnealingRuns() {
        final MaxFitnessEvaluations stop = new MaxFitnessEvaluations(10);
        final SimulatedAnnealing<TestOrder> sa = new SimulatedAnnealing<>(
                stop,
                SIMPLE_GENERATOR,
                SUM_FITNESS,
                2,
                new Random(123)
        );

        final TestOrder best = sa.findSolution();
        assertNotNull(best);
        assertEquals(3, best.size());
    }
}
