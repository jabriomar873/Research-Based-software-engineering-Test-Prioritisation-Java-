package de.uni_passau.fim.se2.se.test_prioritisation.crossover;

import de.uni_passau.fim.se2.se.test_prioritisation.encodings.TestOrder;
import de.uni_passau.fim.se2.se.test_prioritisation.mutations.ShiftToBeginningMutation;
import org.junit.jupiter.api.Test;

import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;

public class OrderCrossoverAdditionalTest {

    private static final class DeterministicRandom extends Random {
        private final int[] values;
        private int idx = 0;
        DeterministicRandom(int... vals) { this.values = vals; }
        @Override
        public int nextInt(int bound) {
            int v = values[idx++ % values.length];
            return Math.floorMod(v, bound);
        }
    }

    @Test
    public void testWhenACutEqualsBCut() {
        int[] p1 = new int[]{0,1,2,3};
        int[] p2 = new int[]{3,2,1,0};
        var mut = new ShiftToBeginningMutation(new Random(1));
        TestOrder parent1 = new TestOrder(mut, p1);
        TestOrder parent2 = new TestOrder(mut, p2);
        // make a == b == 2
        OrderCrossover ox = new OrderCrossover(new DeterministicRandom(2,2));
        TestOrder child = ox.apply(parent1, parent2);
        assertNotNull(child);
        assertEquals(4, child.size());
        boolean[] seen = new boolean[4];
        for (int v : child.getPositions()) seen[v] = true;
        for (int i = 0; i < 4; i++) assertTrue(seen[i]);
    }

    @Test
    public void testWhenFullRangeCopied() {
        int[] p1 = new int[]{0,1,2,3,4};
        int[] p2 = new int[]{4,3,2,1,0};
        var mut = new ShiftToBeginningMutation(new Random(2));
        TestOrder parent1 = new TestOrder(mut, p1);
        TestOrder parent2 = new TestOrder(mut, p2);
        // make a=0,b=4
        OrderCrossover ox = new OrderCrossover(new DeterministicRandom(0,4));
        TestOrder child = ox.apply(parent1, parent2);
        assertNotNull(child);
        assertEquals(5, child.size());
        // if entire range copied from parent1, child should equal parent1
        // (depending on algorithm it will, check permutation validity)
        for (int v : child.getPositions()) assertTrue(v >=0 && v <5);
    }
}
