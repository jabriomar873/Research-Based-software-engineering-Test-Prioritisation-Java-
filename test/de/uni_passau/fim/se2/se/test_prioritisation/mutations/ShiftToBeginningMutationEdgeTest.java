package de.uni_passau.fim.se2.se.test_prioritisation.mutations;

import de.uni_passau.fim.se2.se.test_prioritisation.encodings.TestOrder;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.Random;

public class ShiftToBeginningMutationEdgeTest {

    @Test
    public void nullEncodingThrows() {
        final ShiftToBeginningMutation m = new ShiftToBeginningMutation(new Random(1));
        Assertions.assertThrows(NullPointerException.class, () -> m.apply(null));
    }

    @Test
    public void singleElementReturnsDeepCopy() {
        final ShiftToBeginningMutation m = new ShiftToBeginningMutation(new Random(1));
        final TestOrder t = new TestOrder(m, new int[]{0});
        final TestOrder out = m.apply(t);
        Assertions.assertNotSame(t, out);
        Assertions.assertArrayEquals(t.getPositions(), out.getPositions());
    }
}
