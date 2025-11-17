package de.uni_passau.fim.se2.se.test_prioritisation.crossover;

import de.uni_passau.fim.se2.se.test_prioritisation.encodings.TestOrder;
import de.uni_passau.fim.se2.se.test_prioritisation.mutations.ShiftToBeginningMutation;
import de.uni_passau.fim.se2.se.test_prioritisation.crossover.OrderCrossover;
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

    @org.junit.jupiter.api.Test
    public void testCrossoverEdgeCases() {
        var mut = new de.uni_passau.fim.se2.se.test_prioritisation.mutations.ShiftToBeginningMutation(new Random(2));
        // size 1
        TestOrder p1 = new TestOrder(mut, new int[]{0});
        TestOrder p2 = new TestOrder(mut, new int[]{0});
        OrderCrossover ox = new OrderCrossover(new Random(2));
        TestOrder c = ox.apply(p1, p2);
        assertNotNull(c);
        assertEquals(1, c.size());

        // size 2, identical parents
        TestOrder a = new TestOrder(mut, new int[]{0,1});
        TestOrder b = new TestOrder(mut, new int[]{0,1});
        TestOrder c2 = ox.apply(a,b);
        assertNotNull(c2);
        assertEquals(2, c2.size());
        boolean[] seen = new boolean[2];
        for (int v : c2.getPositions()) seen[v] = true;
        assertTrue(seen[0] && seen[1]);
    }
}
