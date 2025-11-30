package de.uni_passau.fim.se2.se.test_prioritisation.utils;

import de.uni_passau.fim.se2.se.test_prioritisation.examples.AddNumbers;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CoverageTrackerNotMeasuredTest {

    @Test
    public void toStringShowsNotMeasuredIfNotCached() throws Exception {
        CoverageTracker tracker = new CoverageTracker(AddNumbers.class.getName());
        String s = tracker.toString();
        assertTrue(s.contains("Not measured" ) || s.contains("Not measured yet"));
    }
}
