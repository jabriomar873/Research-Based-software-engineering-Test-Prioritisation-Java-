package de.uni_passau.fim.se2.se.test_prioritisation.fitness_functions;

import de.uni_passau.fim.se2.se.test_prioritisation.encodings.TestOrder;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class APLCAdditionalTest {

    @Test
    public void effectiveMZeroReturnsZero() {
        // coverage matrix with no covered lines (all false)
        boolean[][] cov = new boolean[][]{{false, false}, {false, false}};
        APLC aplc = new APLC(cov);
        // create a trivial TestOrder of size 2
        int[] pos = new int[]{0,1};
        TestOrder to = new TestOrder(new de.uni_passau.fim.se2.se.test_prioritisation.mutations.ShiftToBeginningMutation(new java.util.Random(1)), pos);
        double v = aplc.maximise(to);
        assertEquals(0.0, v);
    }

    @Test
    public void computesExpectedAPLC() {
        boolean[][] cov = new boolean[][]{
                {true, false, true},
                {false, true, false}
        };
        APLC aplc = new APLC(cov);
        TestOrder to = new TestOrder(new de.uni_passau.fim.se2.se.test_prioritisation.mutations.ShiftToBeginningMutation(new java.util.Random(1)), new int[]{0,1});
        double v = aplc.maximise(to);
        // expected value computed manually: 1 - (sumTL/(n*effectiveM)) + 1/(2n)
        // ordering [0,1]: TLs are 1,2,1 -> sumTL=4; n=2 effectiveM=3
        double expected = 1.0 - (4.0 / (2.0 * 3.0)) + (1.0 / (2.0 * 2.0));
        assertEquals(expected, v, 1e-9);
    }

    @Test
    public void clampBounds() {
        // construct artificial scenario where aplc formula could exceed 1 or go below 0
        // small heuristic: use n=1 and effectiveM=1 with TL=1 leads to aplc = 1 - (1/(1*1)) + 1/(2*1) = 0.5
        boolean[][] cov = new boolean[][]{{true}};
        APLC aplc = new APLC(cov);
        TestOrder to = new TestOrder(new de.uni_passau.fim.se2.se.test_prioritisation.mutations.ShiftToBeginningMutation(new java.util.Random(1)), new int[]{0});
        double v = aplc.maximise(to);
        assertTrue(v >= 0.0 && v <= 1.0);
    }
}
