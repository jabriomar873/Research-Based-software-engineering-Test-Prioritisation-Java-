package de.uni_passau.fim.se2.se.test_prioritisation.encodings;

import de.uni_passau.fim.se2.se.test_prioritisation.mutations.ShiftToBeginningMutation;
import de.uni_passau.fim.se2.se.test_prioritisation.encodings.TestOrderGenerator;
import de.uni_passau.fim.se2.se.test_prioritisation.encodings.TestOrder;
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

    @org.junit.jupiter.api.Test
    public void testGeneratorMultipleAndEdgeCases() {
        var mut = new ShiftToBeginningMutation(new Random(7));
        TestOrderGenerator gen = new TestOrderGenerator(new Random(2), mut, 4);
        TestOrder t1 = gen.get();
        TestOrder t2 = gen.get();
        // both should be valid permutations
        assertEquals(4, t1.size());
        assertEquals(4, t2.size());
        // they may be different; at least positions arrays should be permutations
        var s1 = new HashSet<Integer>();
        var s2 = new HashSet<Integer>();
        for (int v : t1.getPositions()) s1.add(v);
        for (int v : t2.getPositions()) s2.add(v);
        assertEquals(4, s1.size());
        assertEquals(4, s2.size());

        // edge case: n = 1
        TestOrderGenerator gen1 = new TestOrderGenerator(new Random(3), mut, 1);
        TestOrder t3 = gen1.get();
        assertEquals(1, t3.size());
        assertArrayEquals(new int[]{0}, t3.getPositions());
    }
}
