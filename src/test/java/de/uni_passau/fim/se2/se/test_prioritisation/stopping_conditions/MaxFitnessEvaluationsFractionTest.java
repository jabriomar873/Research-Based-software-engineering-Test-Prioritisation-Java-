package de.uni_passau.fim.se2.se.test_prioritisation.stopping_conditions;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class MaxFitnessEvaluationsFractionTest {

    @Test
    public void testProgressFraction() {
        MaxFitnessEvaluations s = new MaxFitnessEvaluations(4);
        s.notifySearchStarted();
        s.notifyFitnessEvaluation();
        s.notifyFitnessEvaluation();
        assertFalse(s.searchMustStop());
        assertEquals(0.5, s.getProgress(), 1e-9);
        s.notifyFitnessEvaluation();
        assertEquals(0.75, s.getProgress(), 1e-9);
        s.notifyFitnessEvaluation();
        assertTrue(s.searchMustStop());
        assertEquals(1.0, s.getProgress(), 1e-9);
    }
}
