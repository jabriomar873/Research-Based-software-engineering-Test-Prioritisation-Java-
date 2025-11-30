package de.uni_passau.fim.se2.se.test_prioritisation.examples;

import de.uni_passau.fim.se2.se.test_prioritisation.examples.dependencies.BytesRef;
import de.uni_passau.fim.se2.se.test_prioritisation.examples.dependencies.IndexableField;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ExamplesSmokeTest {

    @Test
    public void sparseIntArrayBasicOperations() {
        SparseIntArray s = new SparseIntArray(0);
        assertEquals(0, s.size());
        s.append(5, 42);
        assertEquals(1, s.size());
        assertEquals(42, s.get(5));
        s.put(3, 7);
        assertEquals(7, s.get(3));
        assertTrue(s.indexOfKey(3) >= 0);
        s.delete(3);
        assertEquals(0, s.indexOfKey(3) & 0);
        String repr = s.toString();
        assertNotNull(repr);
        SparseIntArray clone = s.clone();
        assertNotNull(clone);
    }

    @Test
    public void intHashMapBasic() {
        IntHashMap m = new IntHashMap(3, 0.75f);
        assertTrue(m.isEmpty());
        m.put(1, "one");
        assertEquals("one", m.get(1));
        assertTrue(m.contains("one"));
        assertTrue(m.containsValue("one"));
        assertTrue(m.containsKey(1));
        assertEquals("one", m.remove(1));
        assertNull(m.get(1));
        m.clear();
        assertEquals(0, m.size());
    }

    @Test
    public void documentFieldOperations() {
        Document d = new Document();
        IndexableField f1 = new IndexableField() {
            public String name() { return "n"; }
            public BytesRef binaryValue() { return null; }
            public String stringValue() { return "v"; }
            public String toString() { return "Field(n=v)"; }
        };
        d.add(f1);
        assertEquals("v", d.get("n"));
        assertEquals(1, d.getFields().size());
        assertArrayEquals(new String[]{"v"}, d.getValues("n"));
        d.removeField("n");
        assertNull(d.get("n"));
    }

    @Test
    public void rationalOperations() {
        Rational a = new Rational(2, 4);
        a.reduce();
        assertEquals(1, a.num());
        assertEquals(2, a.denom());
        Rational b = new Rational(3, 2);
        a.add(b);
        a.sub(new Rational(1,1));
        a.mul(new Rational(2,1));
        a.div(new Rational(1,2));
        assertFalse(a.equals(new Object()));
        assertTrue(a.gcd(10, 5) == 5);
    }

    @Test
    public void complexOperations() {
        Complex c1 = new Complex(1.0, 2.0);
        Complex c2 = new Complex(0.0, -1.0);
        assertFalse(c1.isPure());
        Complex sum = c1.add(c2);
        assertNotNull(sum);
        Complex prod = c1.multiply(c2);
        assertNotNull(prod);
        Complex p = c1.pow(2.0);
        assertNotNull(p);
        assertEquals(c1.abs(), c1.mod());
        String s = c1.toString();
        assertNotNull(s);
    }

    @Test
    public void liftBasic() {
        Lift lift = new Lift(3, 2);
        assertEquals(3, lift.getTopFloor());
        assertEquals(2, lift.getCapacity());
        lift.addRiders(1);
        assertFalse(lift.isFull());
        lift.addRiders(5);
        assertTrue(lift.isFull());
        lift.call(2);
        assertEquals(2, lift.getCurrentFloor());
    }
}
