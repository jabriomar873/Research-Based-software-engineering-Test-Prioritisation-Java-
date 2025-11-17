package de.uni_passau.fim.se2.se.test_prioritisation.encodings;

import de.uni_passau.fim.se2.se.test_prioritisation.mutations.ShiftToBeginningMutation;
import org.junit.jupiter.api.Test;

import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;

public class TestOrderSelfTest {

    @Test
    public void testSelfReturnsSameType() {
        var mut = new ShiftToBeginningMutation(new Random(1));
        TestOrder t = new TestOrder(mut, new int[]{0,1,2});
        TestOrder s = t.self();
        assertNotNull(s);
        assertEquals(t.getClass(), s.getClass());
        assertArrayEquals(t.getPositions(), s.getPositions());
    }
}
