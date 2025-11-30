package de.uni_passau.fim.se2.se.test_prioritisation;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class MainAlgorithmConverterTest {

    @Test
    public void validConversions() {
        AlgorithmConverter c = new AlgorithmConverter();
        assertEquals(de.uni_passau.fim.se2.se.test_prioritisation.algorithms.SearchAlgorithmType.RANDOM_SEARCH, c.convert("RS"));
        assertEquals(de.uni_passau.fim.se2.se.test_prioritisation.algorithms.SearchAlgorithmType.RANDOM_WALK, c.convert("rw"));
        assertEquals(de.uni_passau.fim.se2.se.test_prioritisation.algorithms.SearchAlgorithmType.SIMULATED_ANNEALING, c.convert("SA"));
        assertEquals(de.uni_passau.fim.se2.se.test_prioritisation.algorithms.SearchAlgorithmType.SIMPLE_GENETIC_ALGORITHM, c.convert("ga"));
    }

    @Test
    public void invalidConversionThrows() {
        AlgorithmConverter c = new AlgorithmConverter();
        assertThrows(IllegalArgumentException.class, () -> c.convert("UNKNOWN"));
    }
}
