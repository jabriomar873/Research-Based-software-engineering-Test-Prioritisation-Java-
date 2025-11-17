package de.uni_passau.fim.se2.se.test_prioritisation.fitness_functions;

import de.uni_passau.fim.se2.se.test_prioritisation.encodings.TestOrder;
import de.uni_passau.fim.se2.se.test_prioritisation.mutations.ShiftToBeginningMutation;
import org.junit.jupiter.api.Test;

import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;

public class APLCAdditionalTest {

    @Test
    public void testAPLCWithLineUncoveredAndOrdering() {
        // 3 tests, 4 lines; line 3 is never covered -> should be ignored
        // make test0 cover two lines so orderings differ
        boolean[][] matrix = new boolean[][]{
            {true, true, false, false},
            {false, true, false, false},
            {false, false, true, false}
        };
        APLC aplc = new APLC(matrix);
        var mut = new ShiftToBeginningMutation(new Random(1));
        TestOrder t1 = new TestOrder(mut, new int[]{0,1,2});
        TestOrder t2 = new TestOrder(mut, new int[]{2,1,0});
        double v1 = aplc.maximise(t1);
        double v2 = aplc.maximise(t2);
        // compute expected values
        int n = 3;
        int effectiveM = 3;
        double expected1 = 1.0 - (5.0 / (n * (double) effectiveM)) + (1.0 / (2.0 * n));
        double expected2 = 1.0 - (6.0 / (n * (double) effectiveM)) + (1.0 / (2.0 * n));
        assertEquals(expected1, v1, 1e-9);
        assertEquals(expected2, v2, 1e-9);
    }

    @Test
    public void testAPLCExactSmallCase() {
        // 1 test covering 2 lines -> deterministic arithmetic
        boolean[][] matrix = new boolean[][]{{true, true}};
        APLC aplc = new APLC(matrix);
        var mut = new ShiftToBeginningMutation(new Random(2));
        TestOrder t = new TestOrder(mut, new int[]{0});
        // n=1, effectiveM=2, sumTL = 1+1 =2 -> aplc = 1 - (2)/(1*2) + 1/(2*1) = 0.5
        assertEquals(0.5, aplc.maximise(t), 1e-9);
        assertEquals(0.5, aplc.applyAsDouble(t), 1e-9);
    }
}
package de.uni_passau.fim.se2.se.test_prioritisation.fitness_functions;

import de.uni_passau.fim.se2.se.test_prioritisation.encodings.TestOrder;
import de.uni_passau.fim.se2.se.test_prioritisation.mutations.ShiftToBeginningMutation;
import org.junit.jupiter.api.Test;

import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;

public class APLCAdditionalTest {

    @Test
    public void testAPLCWithLineUncoveredAndOrdering() {
        // 3 tests, 4 lines; line 3 is never covered -> should be ignored
        // make test0 cover two lines so orderings differ
        boolean[][] matrix = new boolean[][]{
            {true, true, false, false},
            {false, true, false, false},
            {false, false, true, false}
        };
        APLC aplc = new APLC(matrix);
        var mut = new ShiftToBeginningMutation(new Random(1));
        TestOrder t1 = new TestOrder(mut, new int[]{0,1,2});
        TestOrder t2 = new TestOrder(mut, new int[]{2,1,0});
        double v1 = aplc.maximise(t1);
        double v2 = aplc.maximise(t2);
        // compute expected values
        int n = 3;
        int effectiveM = 3;
        double expected1 = 1.0 - (5.0 / (n * (double) effectiveM)) + (1.0 / (2.0 * n));
        double expected2 = 1.0 - (6.0 / (n * (double) effectiveM)) + (1.0 / (2.0 * n));
        assertEquals(expected1, v1, 1e-9);
        assertEquals(expected2, v2, 1e-9);
    }

    @Test
    public void testAPLCExactSmallCase() {
        // 1 test covering 2 lines -> deterministic arithmetic
        boolean[][] matrix = new boolean[][]{{true, true}};
        APLC aplc = new APLC(matrix);
        var mut = new ShiftToBeginningMutation(new Random(2));
        TestOrder t = new TestOrder(mut, new int[]{0});
        // n=1, effectiveM=2, sumTL = 1+1 =2 -> aplc = 1 - (2)/(1*2) + 1/(2*1) = 0.5
        assertEquals(0.5, aplc.maximise(t), 1e-9);
        assertEquals(0.5, aplc.applyAsDouble(t), 1e-9);
    }
}
package de.uni_passau.fim.se2.se.test_prioritisation.fitness_functions;

import de.uni_passau.fim.se2.se.test_prioritisation.encodings.TestOrder;
import de.uni_passau.fim.se2.se.test_prioritisation.mutations.ShiftToBeginningMutation;
import org.junit.jupiter.api.Test;

import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;

public class APLCAdditionalTest {

    @Test
    public void testAPLCWithLineUncoveredAndOrdering() {
        // 3 tests, 4 lines; line 3 is never covered -> should be ignored
        // make test0 cover two lines so orderings differ
        boolean[][] matrix = new boolean[][]{
            {true, true, false, false},
            {false, true, false, false},
            {false, false, true, false}
        };
        APLC aplc = new APLC(matrix);
        var mut = new ShiftToBeginningMutation(new Random(1));
        TestOrder t1 = new TestOrder(mut, new int[]{0,1,2});
        TestOrder t2 = new TestOrder(mut, new int[]{2,1,0});
        double v1 = aplc.maximise(t1);
        double v2 = aplc.maximise(t2);
        // compute expected values
        int n = 3;
        int effectiveM = 3;
        double expected1 = 1.0 - (5.0 / (n * (double) effectiveM)) + (1.0 / (2.0 * n));
        double expected2 = 1.0 - (6.0 / (n * (double) effectiveM)) + (1.0 / (2.0 * n));
        assertEquals(expected1, v1, 1e-9);
        assertEquals(expected2, v2, 1e-9);
    }

    @Test
    public void testAPLCExactSmallCase() {
        // 1 test covering 2 lines -> deterministic arithmetic
        boolean[][] matrix = new boolean[][]{{true, true}};
        APLC aplc = new APLC(matrix);
        var mut = new ShiftToBeginningMutation(new Random(2));
        TestOrder t = new TestOrder(mut, new int[]{0});
        // n=1, effectiveM=2, sumTL = 1+1 =2 -> aplc = 1 - (2)/(1*2) + 1/(2*1) = 0.5
        assertEquals(0.5, aplc.maximise(t), 1e-9);
        assertEquals(0.5, aplc.applyAsDouble(t), 1e-9);
    }
}
package de.uni_passau.fim.se2.se.test_prioritisation.fitness_functions;

import de.uni_passau.fim.se2.se.test_prioritisation.encodings.TestOrder;
import de.uni_passau.fim.se2.se.test_prioritisation.mutations.ShiftToBeginningMutation;
import org.junit.jupiter.api.Test;

import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;

public class APLCAdditionalTest {

    @Test
    public void testAPLCWithLineUncoveredAndOrdering() {
        // 3 tests, 4 lines; line 3 is never covered -> should be ignored
        // make test0 cover two lines so orderings differ
        boolean[][] matrix = new boolean[][]{
            {true, true, false, false},
            {false, true, false, false},
            {false, false, true, false}
        };
        APLC aplc = new APLC(matrix);
        var mut = new ShiftToBeginningMutation(new Random(1));
        TestOrder t1 = new TestOrder(mut, new int[]{0,1,2});
        TestOrder t2 = new TestOrder(mut, new int[]{2,1,0});
        double v1 = aplc.maximise(t1);
        double v2 = aplc.maximise(t2);
        // compute expected values
        int n = 3;
        int effectiveM = 3;
        double expected1 = 1.0 - (5.0 / (n * (double) effectiveM)) + (1.0 / (2.0 * n));
        double expected2 = 1.0 - (6.0 / (n * (double) effectiveM)) + (1.0 / (2.0 * n));
        assertEquals(expected1, v1, 1e-9);
        assertEquals(expected2, v2, 1e-9);
    }

    @Test
    public void testAPLCExactSmallCase() {
        // 1 test covering 2 lines -> deterministic arithmetic
        boolean[][] matrix = new boolean[][]{{true, true}};
        APLC aplc = new APLC(matrix);
        var mut = new ShiftToBeginningMutation(new Random(2));
        TestOrder t = new TestOrder(mut, new int[]{0});
        // n=1, effectiveM=2, sumTL = 1+1 =2 -> aplc = 1 - (2)/(1*2) + 1/(2*1) = 0.5
        assertEquals(0.5, aplc.maximise(t), 1e-9);
        assertEquals(0.5, aplc.applyAsDouble(t), 1e-9);
    }
}
