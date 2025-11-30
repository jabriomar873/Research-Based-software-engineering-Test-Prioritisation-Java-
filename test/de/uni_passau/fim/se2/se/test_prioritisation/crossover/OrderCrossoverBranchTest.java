package de.uni_passau.fim.se2.se.test_prioritisation.crossover;

import de.uni_passau.fim.se2.se.test_prioritisation.encodings.TestOrder;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.Random;

public class OrderCrossoverBranchTest {

    private static final class SeqRandom extends Random {
        private final int[] seq; private int i = 0;
        SeqRandom(final int... s) { this.seq = s; }
        @Override public int nextInt(final int bound) { return Math.abs(seq[(i++) % seq.length]) % bound; }
    }

    @Test
    public void nullParentsThrow() {
        final OrderCrossover oc = new OrderCrossover(new Random(1));
        Assertions.assertThrows(NullPointerException.class, () -> oc.apply(null, null));
        Assertions.assertThrows(NullPointerException.class, () -> oc.apply(new TestOrder(null, new int[]{0}), null));
    }

    @Test
    public void sizeMismatchThrows() {
        final OrderCrossover oc = new OrderCrossover(new Random(1));
        final TestOrder p1 = new TestOrder(new de.uni_passau.fim.se2.se.test_prioritisation.mutations.ShiftToBeginningMutation(new Random(1)), new int[]{0,1,2});
        final TestOrder p2 = new TestOrder(new de.uni_passau.fim.se2.se.test_prioritisation.mutations.ShiftToBeginningMutation(new Random(1)), new int[]{0,1});
        Assertions.assertThrows(IllegalArgumentException.class, () -> oc.apply(p1, p2));
    }

    @Test
    public void aGreaterBPathAndPresentHandling() {
        // seqRandom returns a large first value then small to ensure a > b before swap
        final OrderCrossover oc = new OrderCrossover(new SeqRandom(3, 0));
        final int[] p1arr = new int[]{0,1,2,3};
        final int[] p2arr = new int[]{3,2,1,0};
        final TestOrder p1 = new TestOrder(new de.uni_passau.fim.se2.se.test_prioritisation.mutations.ShiftToBeginningMutation(new Random(1)), p1arr);
        final TestOrder p2 = new TestOrder(new de.uni_passau.fim.se2.se.test_prioritisation.mutations.ShiftToBeginningMutation(new Random(1)), p2arr);

        final TestOrder child = oc.apply(p1, p2);
        Assertions.assertNotNull(child);
        Assertions.assertEquals(4, child.size());
        // check permutation validity
        Assertions.assertTrue(TestOrder.isValid(child.getPositions()));
    }
}
