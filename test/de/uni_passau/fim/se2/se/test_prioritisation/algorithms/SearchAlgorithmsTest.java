package de.uni_passau.fim.se2.se.test_prioritisation.algorithms;

import de.uni_passau.fim.se2.se.test_prioritisation.utils.AlgorithmBuilder;
import de.uni_passau.fim.se2.se.test_prioritisation.encodings.TestOrder;
import de.uni_passau.fim.se2.se.test_prioritisation.algorithms.SearchAlgorithmType;
import org.junit.jupiter.api.Test;

import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;

public class SearchAlgorithmsTest {

    private static boolean[][] sampleMatrix(final int n, final int m) {
        final boolean[][] mat = new boolean[n][m];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                mat[i][j] = (i + j) % 2 == 0;
            }
        }
        return mat;
    }

    @Test
    public void algorithmBuildAndFindSolution() {
        final boolean[][] coverage = sampleMatrix(3, 2);
        final Random rnd = new Random(42);

        for (SearchAlgorithmType type : SearchAlgorithmType.values()) {
            final var alg = AlgorithmBuilder.build(type, 5, coverage, rnd);
            assertNotNull(alg);
            final var solution = alg.findSolution();
            assertNotNull(solution);
            // solutions created by AlgorithmBuilder should be TestOrder instances
            assertTrue(solution instanceof TestOrder);
            assertEquals(3, ((TestOrder) solution).size());
        }
    }

    @Test
    public void constructorsNullArgsThrow() {
        final boolean[][] coverage = sampleMatrix(2, 2);
        final Random rnd = new Random();

        assertThrows(NullPointerException.class, () -> new RandomSearch<>(null, null, null));
        assertThrows(NullPointerException.class, () -> new RandomWalk<>(null, null, null));
        assertThrows(NullPointerException.class, () -> new SimpleGeneticAlgorithm<>(null, null, null, null, null, null));
        assertThrows(NullPointerException.class, () -> new SimulatedAnnealing<>(null, null, null, 1, null));
    }

    @Test
    public void simulatedAnnealingDegreesInvalid() {
        final boolean[][] coverage = sampleMatrix(2, 2);
        final Random rnd = new Random();
        assertThrows(IllegalArgumentException.class, () -> new SimulatedAnnealing<>(new de.uni_passau.fim.se2.se.test_prioritisation.stopping_conditions.MaxFitnessEvaluations(1),
                new de.uni_passau.fim.se2.se.test_prioritisation.encodings.TestOrderGenerator(rnd, new de.uni_passau.fim.se2.se.test_prioritisation.mutations.ShiftToBeginningMutation(rnd), 2),
                new de.uni_passau.fim.se2.se.test_prioritisation.fitness_functions.APLC(coverage),
                0,
                rnd));
    }
}
