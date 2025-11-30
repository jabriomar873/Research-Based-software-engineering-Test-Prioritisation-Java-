package de.uni_passau.fim.se2.se.test_prioritisation.utils;

import org.junit.jupiter.api.Test;

import java.lang.reflect.Field;

import static org.junit.jupiter.api.Assertions.*;

public class CoverageTrackerInjectedTest {

    // A small dummy class to act as the class under test.
    public static class DummyCut {
        public void foo() {
        }
    }

    // A small synthetic test suite with two test cases. Names will be sorted lexicographically.
    public static class DummyCutTest {
        @org.junit.jupiter.api.Test
        public void beta() {
        }

        @org.junit.jupiter.api.Test
        public void alpha() {
        }
    }

    @Test
    public void injectCoverageMatrix_and_dump_and_getTestCases_work() throws Exception {
        final CoverageTracker tracker = new CoverageTracker(DummyCut.class, DummyCutTest.class);

        // Ensure test case detection returns sorted names (alpha, beta)
        final String[] testCases = tracker.getTestCases();
        assertArrayEquals(new String[]{"alpha", "beta"}, testCases);

        // Inject a fake coverage matrix and source lines via reflection to avoid instrumentation.
        final boolean[][] fakeMatrix = new boolean[testCases.length][3];
        fakeMatrix[0][0] = true; // alpha covers line 100
        fakeMatrix[0][1] = false;
        fakeMatrix[0][2] = true;
        fakeMatrix[1][0] = false; // beta covers only last line
        fakeMatrix[1][1] = false;
        fakeMatrix[1][2] = true;

        final Field coverageMatrixField = CoverageTracker.class.getDeclaredField("coverageMatrix");
        coverageMatrixField.setAccessible(true);
        coverageMatrixField.set(tracker, fakeMatrix);

        final Field sourceLinesField = CoverageTracker.class.getDeclaredField("sourceLineNumbers");
        sourceLinesField.setAccessible(true);
        sourceLinesField.set(tracker, new int[]{100, 101, 102});

        final Field cachedField = CoverageTracker.class.getDeclaredField("cached");
        cachedField.setAccessible(true);
        cachedField.setBoolean(tracker, true);

        // Now getCoverageMatrix should return our injected matrix without attempting instrumentation.
        final boolean[][] matrix = tracker.getCoverageMatrix();
        assertSame(fakeMatrix, matrix);

        // toString() / dumpCoverageInfo should contain our lines and test case names.
        final String dump = tracker.toString();
        assertTrue(dump.contains("Coverage of"));
        assertTrue(dump.contains("alpha"));
        assertTrue(dump.contains("beta"));
        assertTrue(dump.contains("line 100"));
        assertTrue(dump.contains("line 102"));

        // Verify that the textual dump indicates covered and MISSED appropriately
        assertTrue(dump.contains("line 100: covered") || dump.contains("line 100: true"));
        assertTrue(dump.contains("line 101: MISSED") || dump.contains("line 101: false"));
    }
}
