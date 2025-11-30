package de.uni_passau.fim.se2.se.test_prioritisation.crossover;

import de.uni_passau.fim.se2.se.test_prioritisation.encodings.TestOrder;
import de.uni_passau.fim.se2.se.test_prioritisation.mutations.ShiftToBeginningMutation;
import org.junit.jupiter.api.Test;

import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;

public class OrderCrossoverTest {

    @Test
    public void testCrossoverProducesValidChild() {
        int[] a = new int[]{0,1,2,3};
        int[] b = new int[]{3,2,1,0};
        var mut = new ShiftToBeginningMutation(new Random(1));
        TestOrder p1 = new TestOrder(mut, a);
        TestOrder p2 = new TestOrder(mut, b);
        OrderCrossover ox = new OrderCrossover(new Random(1));
        TestOrder child = ox.apply(p1, p2);
        assertNotNull(child);
        assertEquals(4, child.size());
        // check it's a permutation
        boolean[] seen = new boolean[4];
        for (int v : child.getPositions()) seen[v] = true;
        for (int i = 0; i < 4; i++) assertTrue(seen[i]);
    }

    @Test
    public void nullParentsThrow() {
        final OrderCrossover oc = new OrderCrossover(new Random(1));
        assertThrows(NullPointerException.class, () -> oc.apply(null, null));
    }

    @Test
    public void differentSizesThrow() {
        final Random rnd = new Random(2);
        final OrderCrossover oc = new OrderCrossover(rnd);
        final int[] a = new int[]{0,1,2};
        final int[] b = new int[]{0,1};
        final TestOrder p1 = new TestOrder(new ShiftToBeginningMutation(rnd), a);
        final TestOrder p2 = new TestOrder(new ShiftToBeginningMutation(rnd), b);
        assertThrows(IllegalArgumentException.class, () -> oc.apply(p1, p2));
    }
}
