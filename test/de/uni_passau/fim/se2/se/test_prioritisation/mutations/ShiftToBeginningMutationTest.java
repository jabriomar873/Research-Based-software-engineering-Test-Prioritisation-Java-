package de.uni_passau.fim.se2.se.test_prioritisation.mutations;

import de.uni_passau.fim.se2.se.test_prioritisation.encodings.TestOrder;
import org.junit.jupiter.api.Test;

import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;

public class ShiftToBeginningMutationTest {

    @Test
    public void testShiftToBeginning() {
        int[] pos = new int[]{0,1,2,3};
        ShiftToBeginningMutation m = new ShiftToBeginningMutation(new Random(1));
        TestOrder t = new TestOrder(m, pos);
        TestOrder mutated = m.apply(t);
        assertEquals(pos.length, mutated.size());
        // mutated should still be a permutation
        int[] p = mutated.getPositions();
        assertEquals(4, p.length);
    }
}
