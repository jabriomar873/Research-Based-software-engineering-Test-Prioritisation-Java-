package de.uni_passau.fim.se2.se.test_prioritisation;

import de.uni_passau.fim.se2.se.test_prioritisation.algorithms.SearchAlgorithmType;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

public class MainReflectionTest {

    @Test
    public void invokePrintSummary() throws Exception {
        Main m = new Main();
        // Prepare dummy results
        Map<SearchAlgorithmType, double[]> results = new HashMap<>();
        results.put(SearchAlgorithmType.RANDOM_SEARCH, new double[]{1.0, 2.0, 3.0});
        results.put(SearchAlgorithmType.SIMULATED_ANNEALING, new double[]{0.5, 0.75});

        Method print = Main.class.getDeclaredMethod("printSummary", Map.class);
        print.setAccessible(true);

        // should not throw
        print.invoke(m, results);
    }
}
