package de.uni_passau.fim.se2.se.test_prioritisation.fitness_functions;

import de.uni_passau.fim.se2.se.test_prioritisation.encodings.TestOrder;
import de.uni_passau.fim.se2.se.test_prioritisation.mutations.ShiftToBeginningMutation;
import org.junit.jupiter.api.Test;

import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;

public class APLCDetailedTest {

    @Test
    public void testSingleTestAllLines() {
        boolean[][] matrix = new boolean[][]{{true, true, true}};
        APLC aplc = new APLC(matrix);
        var mut = new ShiftToBeginningMutation(new Random(1));
        TestOrder t = new TestOrder(mut, new int[]{0});
        // n = 1, effectiveM = 3, sumTL = 3*1 = 3
        // aplc = 1 - (3)/(1*3) + 1/(2*1) = 1 -1 + 0.5 = 0.5
        assertEquals(0.5, aplc.maximise(t), 1e-9);
    }

    @Test
    public void testTwoTestsDifferentCoverageExact() {
        // Two tests, three lines. test0 covers line0 and line2, test1 covers line1
        boolean[][] matrix = new boolean[][]{
                {true, false, true},
                {false, true, false}
        };
        APLC aplc = new APLC(matrix);
        var mut = new ShiftToBeginningMutation(new Random(1));
        TestOrder t1 = new TestOrder(mut, new int[]{0,1});
        TestOrder t2 = new TestOrder(mut, new int[]{1,0});
        double v1 = aplc.maximise(t1);
        double v2 = aplc.maximise(t2);
        // compute expected values manually
        // For t1: n=2, effectiveM=3? actually only lines with at least one covering test -> 3
        // TLs: line0 -> pos1, line1 -> pos2, line2 -> pos1 => sumTL = 1+2+1 =4
        double expected1 = 1.0 - (4.0 / (2.0 * 3.0)) + (1.0 / (2.0 * 2.0));
        assertEquals(expected1, v1, 1e-9);
        // For t2: positions change: TLs = line0 pos2, line1 pos1, line2 pos2 => sumTL=2+1+2=5
        double expected2 = 1.0 - (5.0 / (2.0 * 3.0)) + (1.0 / (2.0 * 2.0));
        assertEquals(expected2, v2, 1e-9);
        assertNotEquals(v1, v2);
    }
}
