package de.uni_passau.fim.se2.se.test_prioritisation.examples;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ComplexAdditionalTest {

    @Test
    public void basicOperationsAndBranches() {
        Complex a = new Complex(3.0, 4.0); // abs = 5
        Complex b = new Complex(1.0, -2.0);

        // abs, mod, norm
        assertEquals(5.0, a.abs(), 1e-9);
        assertEquals(a.abs(), a.mod(), 1e-9);
        assertEquals(a.abs(), a.norm(), 1e-9);

        // add, subtract
        Complex sum = a.add(b);
        assertEquals(4.0, sum.real, 1e-9);
        assertEquals(2.0, sum.imag, 1e-9);

        Complex diff = a.subtract(b);
        assertEquals(2.0, diff.real, 1e-9);
        assertEquals(6.0, diff.imag, 1e-9);

        // multiply complex and scalar
        Complex prod = a.multiply(b);
        // manual multiplication
        double expectedReal = a.real * b.real - a.imag * b.imag;
        double expectedImag = a.real * b.imag + a.imag * b.real;
        assertEquals(expectedReal, prod.real, 1e-9);
        assertEquals(expectedImag, prod.imag, 1e-9);

        Complex scaled = a.multiply(2.0);
        assertEquals(6.0, scaled.real, 1e-9);
        assertEquals(8.0, scaled.imag, 1e-9);

        // negate and conjugate
        Complex neg = a.negate();
        assertEquals(-3.0, neg.real, 1e-9);
        assertEquals(-4.0, neg.imag, 1e-9);

        Complex conj = a.conjugate();
        assertEquals(3.0, conj.real, 1e-9);
        assertEquals(-4.0, conj.imag, 1e-9);

        // divide by complex and scalar
        Complex div = a.divide(b);
        // a / b *should* satisfy multiply(div, b) ~= a
        Complex check = div.multiply(b);
        assertEquals(a.real / 1.0, check.real, 1e-6);
        assertEquals(a.imag / 1.0, check.imag, 1e-6);

        Complex divScalar = a.divide(2.0);
        assertEquals(1.5, divScalar.real, 1e-9);
        assertEquals(2.0, divScalar.imag, 1e-9);

        // inverse: inverse * a ~= 1
        Complex inv = a.inverse();
        Complex one = inv.multiply(a);
        assertEquals(1.0, one.real, 1e-6);
        assertEquals(0.0, one.imag, 1e-6);

        // angle/arg/phase
        double ang = a.angle();
        assertEquals(ang, a.arg(), 1e-12);
        assertEquals(ang, a.phase(), 1e-12);

        // log
        Complex log = a.log();
        assertEquals(Math.log(a.mod()), log.real, 1e-9);

        // pow(double) with positive power
        Complex p2 = a.pow(2.0);
        // consistency: abs(p2) ~= abs(a)^2
        assertEquals(Math.pow(a.abs(), 2.0), p2.abs(), 1e-6);

        // pow(Complex) exercise branch (uses logs/trigs)
        Complex pC = a.pow(new Complex(1.0, 0.5));
        assertNotNull(pC);

        // toString branches: positive imag
        String s1 = a.toString();
        assertTrue(s1.contains("+") || s1.contains("+ "));

        // toString negative imag
        Complex cNeg = new Complex(1.0, -1.5);
        String s2 = cNeg.toString(4);
        assertTrue(s2.contains("-") || s2.contains("- "));

        // isPure true/false
        Complex pure = new Complex(0.0, 2.0);
        assertTrue(pure.isPure());
        assertFalse(a.isPure());
    }
}
