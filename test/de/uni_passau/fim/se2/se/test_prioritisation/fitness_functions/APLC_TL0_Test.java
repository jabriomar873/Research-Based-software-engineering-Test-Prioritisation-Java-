package de.uni_passau.fim.se2.se.test_prioritisation.fitness_functions;

import de.uni_passau.fim.se2.se.test_prioritisation.encodings.TestOrder;
import de.uni_passau.fim.se2.se.test_prioritisation.mutations.Mutation;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class APLC_TL0_Test {

    private static final class DummyMutation implements Mutation<TestOrder> {
        @Override public TestOrder apply(TestOrder encoding) { return encoding.deepCopy(); }
    }

    @Test
    public void columnCoveredOnlyByOutOfOrderRowTriggersTLZero() {
        // coverageMatrix has 3 rows (3 tests), but order has length 2
        // Make column 0 covered only by row index 2 (outside ordering length)
        final boolean[][] matrix = new boolean[][]{
                {false},
                {false},
                {true}
        };

        final APLC aplc = new APLC(matrix);

        final TestOrder order = new TestOrder(new DummyMutation(), new int[]{0,1});
        // This should not throw and should handle the TL==0 continue branch
        final double v = aplc.maximise(order);
        Assertions.assertTrue(v >= 0.0 && v <= 1.0);
    }
}
