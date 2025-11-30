package de.uni_passau.fim.se2.se.test_prioritisation.utils;

import de.uni_passau.fim.se2.se.test_prioritisation.examples.AddNumbers;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CoverageTrackerGetTestCasesTest {

    // a small synthetic test suite defined within the test to exercise getTestCases
    public static class SyntheticTestSuite {
        @org.junit.jupiter.api.Test
        public void aTest() {}

        @org.junit.jupiter.api.Test
        public void bTest() {}
    }

    @Test
    public void getTestCasesFromSyntheticSuite() throws Exception {
        final CoverageTracker tracker = new CoverageTracker(AddNumbers.class, SyntheticTestSuite.class);
        final String[] cases = tracker.getTestCases();
        assertNotNull(cases);
        // lexicographical sorting happens in getTestCases
        assertEquals(2, cases.length);
        assertEquals("aTest", cases[0]);
        assertEquals("bTest", cases[1]);
    }
}
