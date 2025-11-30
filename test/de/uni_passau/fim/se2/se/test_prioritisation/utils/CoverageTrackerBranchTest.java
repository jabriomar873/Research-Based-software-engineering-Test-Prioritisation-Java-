package de.uni_passau.fim.se2.se.test_prioritisation.utils;

import de.uni_passau.fim.se2.se.test_prioritisation.examples.AddNumbers;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class CoverageTrackerBranchTest {

    // A small passing test suite with two test cases that exercise AddNumbers
    public static class PassingTest {

        @Test
        public void testAddSmall() {
            final AddNumbers a = new AddNumbers();
            Assertions.assertEquals(3, a.add(1, 2));
        }

        @Test
        public void testFoo() {
            final AddNumbers a = new AddNumbers();
            Assertions.assertEquals(5, a.foo(1));
        }
    }

    // A test suite whose single test throws an exception to trigger the InvocationTargetException
    public static class FailingTest {

        @Test
        public void failing() {
            throw new RuntimeException("boom");
        }
    }

    @Test
    public void dumpBeforeAndAfterMeasurement() throws Exception {
        final CoverageTracker tracker = new CoverageTracker(AddNumbers.class, PassingTest.class);

        // Before measurement: cached == false path in dumpCoverageInfo
        final String before = tracker.toString();
        Assertions.assertTrue(before.contains("Not measured"), "Expected not measured message before invoking getCoverageMatrix");

        // Instead of invoking the instrumenter (unsupported for current classfile version),
        // simulate a measured state by populating the private fields via reflection and
        // switching the cached flag to true. This exercises the 'measured' branch in dumpCoverageInfo.
        final java.lang.reflect.Field coverageMatrixField = CoverageTracker.class.getDeclaredField("coverageMatrix");
        final java.lang.reflect.Field sourceLinesField = CoverageTracker.class.getDeclaredField("sourceLineNumbers");
        final java.lang.reflect.Field cachedField = CoverageTracker.class.getDeclaredField("cached");
        coverageMatrixField.setAccessible(true);
        sourceLinesField.setAccessible(true);
        cachedField.setAccessible(true);

        // coverageMatrix must have one row per test case in the tracker
        final String[] tests = tracker.getTestCases();
        final boolean[][] synthetic = new boolean[tests.length][1];
        for (int i = 0; i < synthetic.length; i++) {
            synthetic[i][0] = true;
        }
        coverageMatrixField.set(tracker, synthetic);
        sourceLinesField.set(tracker, new int[]{42});
        cachedField.setBoolean(tracker, true);

        // After measurement: cached == true path in dumpCoverageInfo
        final String after = tracker.toString();
        Assertions.assertFalse(after.contains("Not measured"), "Expected measured dump after setting cached flag");
        Assertions.assertTrue(after.contains("line 42"), "Expected dump to include synthetic line number");
    }

    @Test
    public void swallowInvocationTargetException() throws Exception {
        final CoverageTracker tracker = new CoverageTracker(AddNumbers.class, FailingTest.class);

        // Instead of instrumenting and invoking via the memory class loader, call the
        // private execute(Method, Object) method directly via reflection. The method
        // should swallow InvocationTargetException thrown by the invoked test method.
        final java.lang.reflect.Method execMethod = CoverageTracker.class.getDeclaredMethod("execute", java.lang.reflect.Method.class, Object.class);
        execMethod.setAccessible(true);

        final java.lang.reflect.Method failing = FailingTest.class.getDeclaredMethod("failing");
        final Object failingInstance = FailingTest.class.getDeclaredConstructor().newInstance();

        // Invocation should not throw (execute swallows InvocationTargetException internally)
        execMethod.invoke(tracker, failing, failingInstance);
    }
}
