package de.uni_passau.fim.se2.se.test_prioritisation.fitness_functions;

import de.uni_passau.fim.se2.se.test_prioritisation.encodings.TestOrder;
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
}
