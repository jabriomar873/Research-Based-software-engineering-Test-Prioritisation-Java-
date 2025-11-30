package de.uni_passau.fim.se2.se.test_prioritisation.examples;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class IntHashMapTest {

    @Test
    public void constructor_invalid_args() {
        assertThrows(IllegalArgumentException.class, () -> new IntHashMap(-1));
        assertThrows(IllegalArgumentException.class, () -> new IntHashMap(1, 0f));
    }

    @Test
    public void put_get_contains_remove_and_clear() {
        IntHashMap map = new IntHashMap(3, 0.75f);
        assertTrue(map.isEmpty());
        assertEquals(0, map.size());

        map.put(1, "one");
        map.put(2, "two");
        map.put(3, "three");

        assertEquals(3, map.size());
        assertTrue(map.containsKey(2));
        assertTrue(map.containsValue("two"));
        assertTrue(map.contains("two"));

        Object removed = map.remove(2);
        assertEquals("two", removed);
        assertFalse(map.containsKey(2));

        map.clear();
        assertEquals(0, map.size());
        assertNull(map.get(1));
    }

    @Test
    public void rehash_is_triggered_and_entries_remain_accessible() {
        // Small initial capacity and load factor to force rehash
        IntHashMap map = new IntHashMap(1, 0.5f);
        for (int i = 0; i < 10; i++) {
            map.put(i, "v" + i);
        }
        assertEquals(10, map.size());
        for (int i = 0; i < 10; i++) {
            assertEquals("v" + i, map.get(i));
        }
    }

    @Test
    public void contains_null_throws() {
        IntHashMap m = new IntHashMap();
        assertThrows(NullPointerException.class, () -> m.contains(null));
    }
}
