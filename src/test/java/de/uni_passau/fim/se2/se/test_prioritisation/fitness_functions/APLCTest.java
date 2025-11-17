package de.uni_passau.fim.se2.se.test_prioritisation.fitness_functions;

import de.uni_passau.fim.se2.se.test_prioritisation.encodings.TestOrder;
import de.uni_passau.fim.se2.se.test_prioritisation.fitness_functions.APLC;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class APLCTest {

    @Test
    public void testSimpleAPLC() {
        // 2 tests, 2 lines. test0 covers line0, test1 covers line1
        boolean[][] matrix = new boolean[][]{
                {true, false},
                {false, true}
        };
        APLC aplc = new APLC(matrix);
        // ordering [0,1] should cover line0 at pos1 and line1 at pos2
        int[] order = new int[]{0,1};
        var mut = new de.uni_passau.fim.se2.se.test_prioritisation.mutations.ShiftToBeginningMutation(new java.util.Random(1));
        TestOrder t = new TestOrder(mut, order);
        double val = aplc.maximise(t);
        assertTrue(val >= 0 && val <= 1);
    }

    @org.junit.jupiter.api.Test
    public void testEffectiveMZeroAndMinimise() {
        // matrix where no line is covered by any test (columns all false)
        boolean[][] matrix = new boolean[][]{
                {false, false},
                {false, false}
        };
        APLC aplc = new APLC(matrix);
        var mut = new de.uni_passau.fim.se2.se.test_prioritisation.mutations.ShiftToBeginningMutation(new java.util.Random(1));
        TestOrder t = new TestOrder(mut, new int[]{0,1});
        // effectiveM == 0 -> maximise should be 0.0
        assertEquals(0.0, aplc.maximise(t));
        // minimise should be 1.0 in this case
        assertEquals(1.0, aplc.minimise(t));
    }

    @org.junit.jupiter.api.Test
    public void testAPLCDeterministicValues() {
        // 3 tests, 3 lines: test0 covers line0 and line2, test1 covers line1, test2 covers none
        boolean[][] matrix = new boolean[][]{
                {true, false, true},
                {false, true, false},
                {false, false, false}
        };
        APLC aplc = new APLC(matrix);
        var mut = new de.uni_passau.fim.se2.se.test_prioritisation.mutations.ShiftToBeginningMutation(new java.util.Random(1));
        // ordering [0,1,2]
        TestOrder t1 = new TestOrder(mut, new int[]{0,1,2});
        double v1 = aplc.maximise(t1);
        // ordering [1,0,2] should place test1 before test0 thus TLs differ
        TestOrder t2 = new TestOrder(mut, new int[]{1,0,2});
        double v2 = aplc.maximise(t2);
        assertTrue(v1 >= 0 && v1 <= 1);
        assertTrue(v2 >= 0 && v2 <= 1);
        // they should not be equal in this setup
        assertNotEquals(v1, v2);
        // applyAsDouble delegates to maximise
        assertEquals(v1, aplc.applyAsDouble(t1));
    }
}
