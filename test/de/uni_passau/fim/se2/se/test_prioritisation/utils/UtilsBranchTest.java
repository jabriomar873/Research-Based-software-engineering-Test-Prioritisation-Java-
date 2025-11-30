package de.uni_passau.fim.se2.se.test_prioritisation.utils;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class UtilsBranchTest {

    @Test
    public void degreesOfFreedomNegativeThrows() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> Utils.degreesOfFreedom(-1));
    }

    @Test
    public void degreesOfFreedomZeroOrOneReturnsZero() {
        Assertions.assertEquals(0, Utils.degreesOfFreedom(0));
        Assertions.assertEquals(0, Utils.degreesOfFreedom(1));
    }
}
