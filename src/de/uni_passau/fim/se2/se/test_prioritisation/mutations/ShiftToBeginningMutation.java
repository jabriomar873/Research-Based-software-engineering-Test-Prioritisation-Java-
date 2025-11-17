package de.uni_passau.fim.se2.se.test_prioritisation.mutations;

import de.uni_passau.fim.se2.se.test_prioritisation.encodings.TestOrder;

import java.util.Random;

/**
 * A mutation that shifts a test to the beginning of the sequence.
 */
public class ShiftToBeginningMutation implements Mutation<TestOrder> {

    /**
     * The internal source of randomness.
     */
    private final Random random;

    public ShiftToBeginningMutation(final Random random) {
        this.random = random;
    }

    /**
     * Shifts a test to the beginning of the sequence.
     *
     * @param encoding the test order to be mutated
     * @return the mutated test order
     */
    @Override
    public TestOrder apply(TestOrder encoding) {
        if (encoding == null) {
            throw new NullPointerException("encoding");
        }
        final int[] orig = encoding.getPositions();
        final int n = orig.length;
        if (n <= 1) {
            return encoding.deepCopy();
        }

        final int idx = random.nextInt(n);
        // create new ordering with element at idx shifted to beginning
        final int[] newPos = new int[n];
        newPos[0] = orig[idx];
        int k = 1;
        for (int i = 0; i < n; i++) {
            if (i == idx) continue;
            newPos[k++] = orig[i];
        }
        return new TestOrder(this, newPos);
    }
}
