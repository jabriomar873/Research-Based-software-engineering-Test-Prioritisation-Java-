package de.uni_passau.fim.se2.se.test_prioritisation.encodings;

import de.uni_passau.fim.se2.se.test_prioritisation.mutations.ShiftToBeginningMutation;
import org.junit.jupiter.api.Test;

import java.util.HashSet;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;

public class TestOrderGeneratorTest {

    @Test
    public void testGeneratorProducesValidPermutation() {
        var mut = new ShiftToBeginningMutation(new Random(42));
        TestOrderGenerator gen = new TestOrderGenerator(new Random(1), mut, 5);
        TestOrder t = gen.get();
        assertEquals(5, t.size());
        int[] pos = t.getPositions();
        var set = new HashSet<Integer>();
        for (int v : pos) set.add(v);
        assertEquals(5, set.size());
    }
}
