package de.uni_passau.fim.se2.se.test_prioritisation.utils;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class UtilsTest {

    @Test
    public void degreesOfFreedomEdgeCases() {
        assertEquals(0, Utils.degreesOfFreedom(0));
        assertEquals(0, Utils.degreesOfFreedom(1));
        assertEquals(4, Utils.degreesOfFreedom(5));
    }
}
