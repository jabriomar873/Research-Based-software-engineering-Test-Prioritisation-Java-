package de.uni_passau.fim.se2.se.test_prioritisation.examples;

import de.uni_passau.fim.se2.se.test_prioritisation.examples.dependencies.BytesRef;
import de.uni_passau.fim.se2.se.test_prioritisation.examples.dependencies.IndexableField;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class DocumentTest {

    private static class SimpleBytesRef implements BytesRef {
        private final byte[] data;

        public SimpleBytesRef(byte[] data) {
            this.data = data;
        }

        @Override
        public BytesRef clone() {
            return new SimpleBytesRef(data.clone());
        }

        @Override
        public int hashCode() {
            int h = 1;
            for (byte b : data) h = 31 * h + b;
            return h;
        }

        @Override
        public boolean equals(Object other) {
            if (!(other instanceof SimpleBytesRef)) return false;
            byte[] o = ((SimpleBytesRef) other).data;
            if (o.length != data.length) return false;
            for (int i = 0; i < data.length; i++) if (o[i] != data[i]) return false;
            return true;
        }

        @Override
        public String toString() {
            StringBuilder sb = new StringBuilder("[");
            for (int i = 0; i < data.length; i++) {
                if (i > 0) sb.append(' ');
                sb.append(String.format("0x%02x", data[i]));
            }
            sb.append(']');
            return sb.toString();
        }

        @Override
        public int compareTo(BytesRef o) {
            return Integer.compare(this.hashCode(), o.hashCode());
        }
    }

    private static class SimpleField implements IndexableField {
        private final String name;
        private final BytesRef bytes;
        private final String str;

        SimpleField(String name, BytesRef bytes, String str) {
            this.name = name;
            this.bytes = bytes;
            this.str = str;
        }

        @Override
        public String name() {
            return name;
        }

        @Override
        public BytesRef binaryValue() {
            return bytes;
        }

        @Override
        public String stringValue() {
            return str;
        }

        @Override
        public String toString() {
            return "F(" + name + ":" + (str != null ? str : bytes) + ")";
        }
    }

    @Test
    public void add_get_and_remove_fields_behaviour() {
        Document d = new Document();
        assertEquals(0, d.getFields().size());

        SimpleField f1 = new SimpleField("a", null, "one");
        SimpleField f2 = new SimpleField("b", new SimpleBytesRef(new byte[]{1, 2}), null);
        SimpleField f3 = new SimpleField("a", new SimpleBytesRef(new byte[]{3}), "three");

        d.add(f1);
        d.add(f2);
        d.add(f3);

        // getField returns first field with that name
        assertSame(f1, d.getField("a"));

        // getFields returns all matching
        IndexableField[] as = d.getFields("a");
        assertEquals(2, as.length);

        // getValues returns only string values
        String[] vals = d.getValues("a");
        assertArrayEquals(new String[]{"one", "three"}, vals);

        // get returns first string value, or null if none
        assertEquals("one", d.get("a"));
        assertNull(d.get("b"));

        // getBinaryValues returns byte refs only
        BytesRef[] bvals = d.getBinaryValues("b");
        assertEquals(1, bvals.length);
        assertTrue(bvals[0] instanceof SimpleBytesRef);

        // getBinaryValue returns first non-null binary
        assertNotNull(d.getBinaryValue("b"));
        // there is a later 'a' field with a binary value, so getBinaryValue returns it
        assertNotNull(d.getBinaryValue("a"));

        // toString contains fields
        String s = d.toString();
        assertTrue(s.contains("F(a:one)") || s.contains("F(a:"));

        // removeField removes first occurrence only
        d.removeField("a");
        IndexableField[] after = d.getFields("a");
        assertEquals(1, after.length);

        // removeFields removes all
        d.removeFields("a");
        assertEquals(0, d.getFields("a").length);

        // clear empties document
        d.clear();
        assertEquals(0, d.getFields().size());
    }
}
