package de.uni_passau.fim.se2.se.test_prioritisation.stopping_conditions;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class MaxFitnessEvaluationsTest {

    @Test
    public void testStopAfterMax() {
        MaxFitnessEvaluations s = new MaxFitnessEvaluations(3);
        s.notifySearchStarted();
        assertFalse(s.searchMustStop());
        s.notifyFitnessEvaluation();
        s.notifyFitnessEvaluation();
        assertFalse(s.searchMustStop());
        s.notifyFitnessEvaluation();
        assertTrue(s.searchMustStop());
        assertEquals(1.0, s.getProgress());
    }
}
