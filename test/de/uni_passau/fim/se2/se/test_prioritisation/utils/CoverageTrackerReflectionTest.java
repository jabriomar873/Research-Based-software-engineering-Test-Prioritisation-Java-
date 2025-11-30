package de.uni_passau.fim.se2.se.test_prioritisation.utils;

import org.junit.jupiter.api.Test;

import java.io.InputStream;
import java.lang.reflect.Method;

import static org.junit.jupiter.api.Assertions.*;

public class CoverageTrackerReflectionTest {

    @Test
    public void invoke_loader_paths_using_reflection() throws Exception {
        // Use local dummy classes for the CUT and its test suite
        class DummyCutRef {
            public void some() {}
        }

        class DummyCutRefTest {
            @org.junit.jupiter.api.Test
            public void t1() {}

            @org.junit.jupiter.api.Test
            public void t2() {}
        }

        final Class<?> cut = DummyCutRef.class;
        final Class<?> testSuite = DummyCutRefTest.class;

        final CoverageTracker tracker = new CoverageTracker(cut, testSuite);

        // Access private getClassStream method
        final Method getClassStream = CoverageTracker.class.getDeclaredMethod("getClassStream", String.class);
        getClassStream.setAccessible(true);
        final InputStream stream = (InputStream) getClassStream.invoke(tracker, cut.getName());
        assertNotNull(stream);

        // Create a MemoryClassLoader and call private addDefinitionAndLoad(Class, MemoryClassLoader)
        final CoverageTracker.MemoryClassLoader loader = new CoverageTracker.MemoryClassLoader();
        final Method addDefAndLoad = CoverageTracker.class.getDeclaredMethod("addDefinitionAndLoad", Class.class, CoverageTracker.MemoryClassLoader.class);
        addDefAndLoad.setAccessible(true);

        final Class<?> loaded = (Class<?>) addDefAndLoad.invoke(tracker, cut, loader);
        assertNotNull(loaded);
        // The loaded class should have the same simple name
        assertEquals(cut.getSimpleName(), loaded.getSimpleName());
    }
}
