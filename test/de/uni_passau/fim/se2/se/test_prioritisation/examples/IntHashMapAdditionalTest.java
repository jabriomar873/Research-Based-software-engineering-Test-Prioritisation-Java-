package de.uni_passau.fim.se2.se.test_prioritisation.examples;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class IntHashMapAdditionalTest {

    @Test
    public void constructorsValidateArgs() {
        assertThrows(IllegalArgumentException.class, () -> new IntHashMap(-1));
        assertThrows(IllegalArgumentException.class, () -> new IntHashMap(1, 0.0f));
    }

    @Test
    public void putGetRemoveAndRehash() {
        IntHashMap m = new IntHashMap(2, 0.5f); // threshold = 1
        assertTrue(m.isEmpty());
        // put first value
        assertNull(m.put(1, "one"));
        assertEquals("one", m.get(1));
        assertTrue(m.containsKey(1));
        assertFalse(m.isEmpty());
        // put a second value triggers rehash
        assertNull(m.put(2, "two"));
        assertEquals("two", m.get(2));
        // update existing key
        assertEquals("one", m.put(1, "uno"));
        assertEquals("uno", m.get(1));
        // remove
        assertEquals("uno", m.remove(1));
        assertNull(m.get(1));
        // contains null should throw
        assertThrows(NullPointerException.class, () -> m.contains(null));
        // insert colliding key to force chaining and remove prev!=null branch
        IntHashMap mm = new IntHashMap(2, 0.75f);
        mm.put(1, "one");
        mm.put(3, "three"); // likely same bucket as 1 with small capacity
        assertEquals("three", mm.remove(3));
    }
}
