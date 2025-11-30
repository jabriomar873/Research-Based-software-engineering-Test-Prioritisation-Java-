package de.uni_passau.fim.se2.se.test_prioritisation.utils;

import de.uni_passau.fim.se2.se.test_prioritisation.encodings.TestOrder;
import de.uni_passau.fim.se2.se.test_prioritisation.mutations.Mutation;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.nio.file.Files;

import static org.junit.jupiter.api.Assertions.*;

public class UtilsAdditionalTest {

    @Test
    public void parseCoverageMatrixAndRectangularChecks() throws Exception {
        final String matrix = "[[true, false], [false, true]]";
        final File tmp = Files.createTempFile("cov", ".txt").toFile();
        tmp.deleteOnExit();
        Files.writeString(tmp.toPath(), matrix);

        final boolean[][] parsed = Utils.parseCoverageMatrix(tmp);
        assertNotNull(parsed);
        assertEquals(2, parsed.length);
        assertArrayEquals(new boolean[]{true, false}, parsed[0]);
        assertArrayEquals(new boolean[]{false, true}, parsed[1]);

        // isRectangularMatrix should return true for rectangular matrices
        assertTrue(Utils.isRectangularMatrix(parsed));

        // Non-rectangular case
        final boolean[][] nonRect = new boolean[][]{{true, false}, {true}};
        assertFalse(Utils.isRectangularMatrix(nonRect));
    }

    @Test
    public void getTestCaseOrderSimple() {
        final String[] testCases = new String[]{"a", "b", "c"};

        final Mutation<TestOrder> noop = encoding -> encoding.deepCopy();
        final TestOrder order = new TestOrder(noop, new int[]{2, 0, 1});

        final String orderStr = Utils.getTestCaseOrder(testCases, order);
        assertNotNull(orderStr);
        assertTrue(orderStr.contains("c"));
        assertTrue(orderStr.contains("a"));
        assertTrue(orderStr.contains("b"));
        assertTrue(orderStr.indexOf("c") < orderStr.indexOf("a"));
    }
}
