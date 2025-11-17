package de.uni_passau.fim.se2.se.test_prioritisation.encodings;

import de.uni_passau.fim.se2.se.test_prioritisation.mutations.ShiftToBeginningMutation;
import org.junit.jupiter.api.Test;

import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;

public class TestOrderTest {

    @Test
    public void testIsValidAndDeepCopy() {
        int[] positions = new int[]{2,0,1};
        var mut = new ShiftToBeginningMutation(new Random(1));
        TestOrder o = new TestOrder(mut, positions);
        assertTrue(TestOrder.isValid(positions));

        TestOrder copy = o.deepCopy();
        assertNotSame(o, copy);
        assertArrayEquals(o.getPositions(), copy.getPositions());
    }

    @Test
    public void testInvalid() {
        int[] bad = new int[]{0,0};
        var mut = new ShiftToBeginningMutation(new Random(1));
        assertFalse(TestOrder.isValid(bad));
        int[] outOfRange = new int[]{0,3};
        assertFalse(TestOrder.isValid(outOfRange));
    }
}
