package de.uni_passau.fim.se2.se.test_prioritisation.examples;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class SparseIntArrayTest {

    @Test
    public void growSize_behaviour() {
        assertEquals(8, SparseIntArray.growSize(0));
        assertEquals(8, SparseIntArray.growSize(4));
        assertEquals(7, SparseIntArray.growSize(5));
        assertEquals(15, SparseIntArray.growSize(10));
    }

    @Test
    public void append_put_and_toString_and_ordering() {
        SparseIntArray s = new SparseIntArray(0);
        assertEquals(0, s.size());

        s.append(10, 100);
        s.append(20, 200);
        // append with key <= last should delegate to put
        s.append(15, 150);

        assertEquals(3, s.size());
        // keys should be in ascending order
        assertEquals(10, s.keyAt(0));
        assertEquals(15, s.keyAt(1));
        assertEquals(20, s.keyAt(2));

        // values
        assertEquals(100, s.valueAt(0));
        assertEquals(150, s.valueAt(1));
        assertEquals(200, s.valueAt(2));

        final String rep = s.toString();
        assertTrue(rep.contains("10=100"));
        assertTrue(rep.contains("15=150"));
        assertTrue(rep.contains("20=200"));
    }

    @Test
    public void put_replace_and_delete_and_removeAt() {
        SparseIntArray s = new SparseIntArray(3);
        s.put(1, 11);
        s.put(3, 33);
        s.put(5, 55);
        assertEquals(3, s.size());

        // replace existing
        s.put(3, 333);
        assertEquals(333, s.get(3));

        // delete non-existing key does nothing
        s.delete(2);
        assertEquals(3, s.size());

        // delete existing key
        s.delete(3);
        assertEquals(2, s.size());
        assertTrue(s.indexOfKey(3) < 0);
    }

    @Test
    public void indexOfValue_and_indexOfKey_and_binarySearch_results() {
        SparseIntArray s = new SparseIntArray();
        s.put(2, 22);
        s.put(4, 44);
        s.put(6, 66);

        assertEquals(1, s.indexOfValue(44));
        assertEquals(-1, s.indexOfValue(99));

        assertTrue(s.indexOfKey(2) >= 0);
        assertTrue(s.indexOfKey(3) < 0); // insertion point complement
    }

    @Test
    public void clear_and_clone() {
        SparseIntArray s = new SparseIntArray();
        s.put(7, 77);
        s.put(8, 88);
        assertEquals(2, s.size());

        SparseIntArray c = s.clone();
        assertNotNull(c);
        assertEquals(2, c.size());
        assertEquals(s.toString(), c.toString());

        s.clear();
        assertEquals(0, s.size());
        // clone remains unchanged
        assertEquals(2, c.size());
    }

    @Test
    public void appendElement_and_insertElement_resize_paths() {
        SparseIntArray s = new SparseIntArray(1);
        // force many appends to trigger resizing
        for (int i = 0; i < 20; i++) {
            s.put(i * 2, i);
        }
        assertEquals(20, s.size());

        // insert in the middle
        s.put(15, 1500);
        assertTrue(s.indexOfKey(15) >= 0);
        assertEquals(1500, s.get(15));
    }
}
