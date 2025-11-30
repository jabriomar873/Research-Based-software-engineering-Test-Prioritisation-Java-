package de.uni_passau.fim.se2.se.test_prioritisation.fitness_functions;

import de.uni_passau.fim.se2.se.test_prioritisation.encodings.TestOrder;
import de.uni_passau.fim.se2.se.test_prioritisation.mutations.Mutation;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class APLCBranchTest {

    private static final class DummyMutation implements Mutation<TestOrder> {
        @Override
        public TestOrder apply(final TestOrder encoding) {
            return encoding.deepCopy();
        }
    }

    @Test
    public void effectiveMZeroReturnsZero() {
        final boolean[][] matrix = new boolean[][]{{false}, {false}}; // no line covered
        final APLC aplc = new APLC(matrix);

        final TestOrder order = new TestOrder(new DummyMutation(), new int[]{0});
        final double value = aplc.maximise(order);
        Assertions.assertEquals(0.0, value, 1e-12);
    }

    @Test
    public void normalCaseComputesExpectedValue() {
        // two tests and two lines; each test covers a distinct line
        final boolean[][] matrix = new boolean[][]{
                {true, false},
                {false, true}
        };
        final APLC aplc = new APLC(matrix);
        final TestOrder order = new TestOrder(new DummyMutation(), new int[]{0, 1});
        final double value = aplc.maximise(order);
        // Calculated: sumTL = 1 + 2 = 3, n=2, effectiveM=2 => 1 - (3/(2*2)) + 1/(2*2) = 0.5
        Assertions.assertEquals(0.5, value, 1e-12);
    }
}
