package de.uni_passau.fim.se2.se.test_prioritisation.utils;

import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.*;

public class SlidingDoublePairTest {

    @Test
    public void slidingPairsProduced() {
        double[] src = new double[]{1.0, 2.0, 3.0, 4.0};
        final List<double[]> pairs = SlidingDoublePair.of(src).collect(Collectors.toList());
        assertEquals(3, pairs.size());
        assertArrayEquals(new double[]{1.0, 2.0}, pairs.get(0));
        assertArrayEquals(new double[]{2.0, 3.0}, pairs.get(1));
        assertArrayEquals(new double[]{3.0, 4.0}, pairs.get(2));
        // estimateSize and characteristics
        final var sp = new SlidingDoublePair(new double[]{5.0,6.0,7.0});
        assertEquals(2, sp.estimateSize());
        assertTrue(sp.characteristics() > 0);
    }
}
