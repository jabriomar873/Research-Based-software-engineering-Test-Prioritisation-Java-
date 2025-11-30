package de.uni_passau.fim.se2.se.test_prioritisation.examples;

import de.uni_passau.fim.se2.se.test_prioritisation.examples.dependencies.BytesRef;
import de.uni_passau.fim.se2.se.test_prioritisation.examples.dependencies.IndexableField;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class DocumentAdditionalTest {

    static class SimpleField implements IndexableField {
        private final String name;
        private final String s;
        private final BytesRef b;

        SimpleField(String name, String s, BytesRef b) {
            this.name = name;
            this.s = s;
            this.b = b;
        }

        @Override
        public String name() { return name; }

        @Override
        public BytesRef binaryValue() { return b; }

        @Override
        public String stringValue() { return s; }

        @Override
        public String toString() {
            return "F(" + name + ":" + (s==null?"<null>":s) + ")";
        }
    }

    static class SimpleBytesRef implements BytesRef {
        private final byte[] data;
        SimpleBytesRef(byte[] data) { this.data = data; }
        @Override public BytesRef clone() { return new SimpleBytesRef(data); }
        @Override public int hashCode() { int h=1; for(byte b: data) h=31*h + (b&0xff); return h; }
        @Override public boolean equals(Object other) { return other instanceof SimpleBytesRef && java.util.Arrays.equals(data, ((SimpleBytesRef)other).data); }
        @Override public String toString() { StringBuilder sb = new StringBuilder("["); for(byte b: data) sb.append(String.format("0x%02x ", b)); sb.append("]"); return sb.toString(); }
        @Override public int compareTo(BytesRef other) { return Integer.compare(this.hashCode(), other.hashCode()); }
    }

    @Test
    public void addRemoveAndGetters() {
        Document d = new Document();
        SimpleField f1 = new SimpleField("a", "alpha", null);
        SimpleField f2 = new SimpleField("a", null, new SimpleBytesRef(new byte[]{1,2}));
        SimpleField f3 = new SimpleField("b", "beta", null);

        d.add(f1);
        d.add(f2);
        d.add(f3);

        assertEquals(f1, d.getField("a"));
        assertEquals(2, d.getFields("a").length);
        assertEquals("alpha", d.get("a"));
        assertNull(d.get("nonexistent"));

        BytesRef[] bins = d.getBinaryValues("a");
        assertEquals(1, bins.length);
        assertEquals(new SimpleBytesRef(new byte[]{1,2}), bins[0]);

        BytesRef single = d.getBinaryValue("a");
        assertNotNull(single);

        String[] vals = d.getValues("b");
        assertArrayEquals(new String[]{"beta"}, vals);

        d.removeField("a");
        assertEquals(1, d.getFields("a").length);

        d.removeFields("a");
        assertEquals(0, d.getFields("a").length);

        String s = d.toString();
        assertTrue(s.startsWith("Document<"));

        d.clear();
        assertEquals(0, d.getFields().size());
    }
}
