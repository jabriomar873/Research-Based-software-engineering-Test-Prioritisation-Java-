package de.uni_passau.fim.se2.se.test_prioritisation.algorithms;

import de.uni_passau.fim.se2.se.test_prioritisation.utils.AlgorithmBuilder;
import org.junit.jupiter.api.Test;

import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;

public class GeneticAndSAIntegrationTest {

    private static boolean[][] smallMatrix() {
        return new boolean[][]{
                {true, false, true},
                {false, true, false},
                {true, true, false}
        };
    }

    @Test
    public void simpleGeneticAlgorithmRuns() {
        boolean[][] cov = smallMatrix();
        var alg = AlgorithmBuilder.build(SearchAlgorithmType.SIMPLE_GENETIC_ALGORITHM, 50, cov, new Random(42));
        var sol = alg.findSolution();
        assertNotNull(sol);
    }

    @Test
    public void simulatedAnnealingRuns() {
        boolean[][] cov = smallMatrix();
        var alg = AlgorithmBuilder.build(SearchAlgorithmType.SIMULATED_ANNEALING, 50, cov, new Random(123));
        var sol = alg.findSolution();
        assertNotNull(sol);
    }
}
