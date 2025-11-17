package de.uni_passau.fim.se2.se.test_prioritisation.mutations;

import de.uni_passau.fim.se2.se.test_prioritisation.encodings.TestOrder;
import org.junit.jupiter.api.Test;

import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;

public class ShiftToBeginningMutationAdditionalTest {

    private static final class FixedRandom extends Random {
        private final int fixed;
        FixedRandom(int fixed) { this.fixed = fixed; }
        @Override public int nextInt(int bound) { return Math.floorMod(fixed, bound); }
    }

    @Test
    public void testIndexZeroLeavesUnchanged() {
        var mut = new ShiftToBeginningMutation(new FixedRandom(0));
        TestOrder t = new TestOrder(mut, new int[]{0,1,2});
        TestOrder res = mut.apply(t);
        assertArrayEquals(t.getPositions(), res.getPositions());
    }

    @Test
    public void testIndexLastMovesToFront() {
        // choose index 2 in 3-sized order
        var mut = new ShiftToBeginningMutation(new FixedRandom(2));
        TestOrder t = new TestOrder(mut, new int[]{0,1,2});
        TestOrder res = mut.apply(t);
        int[] got = res.getPositions();
        assertEquals(3, got.length);
        assertEquals(2, got[0]);
    }
}
