package de.uni_passau.fim.se2.se.test_prioritisation.encodings;

import de.uni_passau.fim.se2.se.test_prioritisation.mutations.ShiftToBeginningMutation;
import org.junit.jupiter.api.Test;

import java.util.HashSet;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;

public class TestOrderGeneratorAdditionalTest {

    @Test
    public void testGeneratorSizeOneAndTwo() {
        var mut = new ShiftToBeginningMutation(new Random(42));
        TestOrderGenerator g1 = new TestOrderGenerator(new Random(1), mut, 1);
        TestOrder t1 = g1.get();
        assertEquals(1, t1.size());
        TestOrderGenerator g2 = new TestOrderGenerator(new Random(2), mut, 2);
        TestOrder t2 = g2.get();
        assertEquals(2, t2.size());
        var s = new HashSet<Integer>();
        for (int v : t2.getPositions()) s.add(v);
        assertEquals(2, s.size());
    }
}
