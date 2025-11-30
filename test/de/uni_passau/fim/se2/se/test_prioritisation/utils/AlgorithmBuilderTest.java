package de.uni_passau.fim.se2.se.test_prioritisation.utils;

import de.uni_passau.fim.se2.se.test_prioritisation.algorithms.SearchAlgorithmType;
import de.uni_passau.fim.se2.se.test_prioritisation.algorithms.SearchAlgorithm;
import org.junit.jupiter.api.Test;

import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;

public class AlgorithmBuilderTest {

    @Test
    public void buildAllAlgorithms() {
        final boolean[][] matrix = new boolean[][]{{true, false, true}, {false, true, false}, {true, true, false}};
        for (SearchAlgorithmType t : SearchAlgorithmType.values()) {
            final SearchAlgorithm<?> alg = AlgorithmBuilder.build(t, 5, matrix, new Random(42));
            assertNotNull(alg, "algorithm must be instantiated for " + t);
            assertNotNull(alg.getStoppingCondition());
        }
    }
}
