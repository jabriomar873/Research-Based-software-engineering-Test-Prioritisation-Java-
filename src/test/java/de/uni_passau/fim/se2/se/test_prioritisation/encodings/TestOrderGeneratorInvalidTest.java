package de.uni_passau.fim.se2.se.test_prioritisation.encodings;

import de.uni_passau.fim.se2.se.test_prioritisation.mutations.ShiftToBeginningMutation;
import org.junit.jupiter.api.Test;

import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;

public class TestOrderGeneratorInvalidTest {

    @Test
    public void nullRandomOrMutationThrows() {
        var mut = new ShiftToBeginningMutation(new Random(1));
        assertThrows(NullPointerException.class, () -> new TestOrderGenerator(null, mut, 3));
        assertThrows(NullPointerException.class, () -> new TestOrderGenerator(new Random(1), null, 3));
    }

    @Test
    public void nonPositiveTestCasesThrows() {
        var mut = new ShiftToBeginningMutation(new Random(2));
        assertThrows(IllegalArgumentException.class, () -> new TestOrderGenerator(new Random(1), mut, 0));
        assertThrows(IllegalArgumentException.class, () -> new TestOrderGenerator(new Random(1), mut, -5));
    }
}
