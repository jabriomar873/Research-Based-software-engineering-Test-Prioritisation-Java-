package de.uni_passau.fim.se2.se.test_prioritisation.encodings;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class TestOrderInvalidTest {

    @Test
    public void testInvalidDuplicates() {
        int[] dup = new int[]{0,0,2};
        assertFalse(TestOrder.isValid(dup));
    }

    @Test
    public void testInvalidMissingIndex() {
        int[] miss = new int[]{0,2,3};
        assertFalse(TestOrder.isValid(miss));
    }

    @Test
    public void testInvalidOutOfRange() {
        int[] out = new int[]{0,-1,2};
        assertFalse(TestOrder.isValid(out));
        int[] out2 = new int[]{0,1,5};
        assertFalse(TestOrder.isValid(out2));
    }
}
