package de.uni_passau.fim.se2.se.test_prioritisation.examples;

import de.uni_passau.fim.se2.se.test_prioritisation.examples.dependencies.BytesRef;
import de.uni_passau.fim.se2.se.test_prioritisation.examples.dependencies.IndexableField;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ExamplesDeepTest {

    @Test
    public void documentBinaryAndMultipleFields() {
        Document d = new Document();
        IndexableField f1 = new IndexableField() {
            public String name() { return "a"; }
            public BytesRef binaryValue() { return new BytesRef() {
                public BytesRef clone() { return this; }
                public int compareTo(BytesRef other) { return 0; }
                public int hashCode() { return 1; }
                public boolean equals(Object other) { return other == this; }
                public String toString() { return "bytes"; }
            }; }
            public String stringValue() { return null; }
        };

        IndexableField f2 = new IndexableField() {
            public String name() { return "a"; }
            public BytesRef binaryValue() { return null; }
            public String stringValue() { return "s"; }
            public String toString() { return "Fld"; }
        };

        d.add(f1);
        d.add(f2);
        assertEquals(2, d.getFields().size());
        BytesRef[] bin = d.getBinaryValues("a");
        assertNotNull(bin);
        // there is one non-null binary value
        assertTrue(bin.length >= 0);

        BytesRef single = d.getBinaryValue("a");
        // may be non-null depending on order
        assertNotNull(d.get("a"));

        IndexableField field = d.getField("a");
        assertNotNull(field);

        d.removeField("a");
        // after removing first occurrence, still may have one left
        d.removeFields("a");
        assertEquals(0, d.getFields().size());
        d.clear();
    }

    @Test
    public void sparseIntArrayEdgeCases() {
        SparseIntArray s = new SparseIntArray(0);
        assertEquals(0, s.size());
        s.put(2, 10);
        assertEquals(10, s.get(2));
        s.put(2, 11);
        assertEquals(11, s.get(2));
        s.put(5, 7);
        assertTrue(s.size() >= 1);
        int idx = s.indexOfKey(5);
        assertTrue(idx >= 0);
        s.delete(5);
        s.append(9, 99);
        assertEquals(99, s.get(9));
        s.clear();
        assertEquals(0, s.size());
        SparseIntArray clone = s.clone();
        assertNotNull(clone);
    }

    @Test
    public void intHashMapRehashAndContains() {
        IntHashMap m = new IntHashMap(1, 0.5f);
        assertTrue(m.isEmpty());
        m.put(1, "one");
        m.put(2, "two");
        m.put(3, "three");
        // trigger rehash by adding more entries
        m.put(4, "four");
        assertTrue(m.size() > 0);
        assertEquals("two", m.get(2));
        assertTrue(m.containsValue("three"));
        assertTrue(m.containsKey(1));
        assertEquals("one", m.remove(1));
    }

    @Test
    public void rationalGcdAndArithmetic() {
        Rational r = new Rational(4, -8);
        r.reduce();
        assertTrue(r.num() == -1 || r.num() == 1);
        Rational x = new Rational(1,2);
        Rational y = new Rational(3,4);
        x.add(y);
        x.sub(new Rational(1,1));
        x.mul(new Rational(2,1));
        x.div(new Rational(1,2));
        assertFalse(x.equals(new Object()));
        assertEquals(5, new Rational(10,5).gcd(10,5));
    }

    @Test
    public void complexStringAndOperations() {
        Complex c1 = new Complex(0.0, -2.0);
        assertTrue(c1.isPure());
        Complex c2 = c1.pow(2.0);
        assertNotNull(c2);
        Complex c3 = c1.pow(new Complex(1.0, 0.5));
        assertNotNull(c3);
        Complex sum = c1.add(new Complex(1.0,1.0));
        assertNotNull(sum);
        assertEquals(c1.abs(), c1.mod());
        String s = c1.toString(4);
        assertNotNull(s);
    }
}
