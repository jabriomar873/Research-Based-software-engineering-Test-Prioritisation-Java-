package de.uni_passau.fim.se2.se.test_prioritisation.examples;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class AddNumbersAdditionalTest {

    @Test
    public void branchesCovered() {
        AddNumbers a = new AddNumbers();
        // default
        assertEquals(5, a.add(2,3));
        // triggers num1>222
        assertEquals(334, a.add(223, 1));
        // triggers special value 3445
        assertEquals(3, a.add(3445, 0));
    }

    @Test
    public void fooLength() {
        AddNumbers a = new AddNumbers();
        assertEquals(6, a.foo(1));
    }
}
