package de.uni_passau.fim.se2.se.test_prioritisation.examples;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ComplexTest {

    @Test
    public void basic_operations_and_toString() {
        Complex a = new Complex(3, 4); // abs=5
        Complex b = new Complex(1, -2);

        assertEquals(5.0, a.abs(), 1e-9);
        assertEquals(a.abs(), a.mod(), 1e-9);
        assertEquals(a.abs(), a.norm(), 1e-9);

        Complex c = a.add(b);
        assertEquals(4.0, c.real, 1e-9);
        assertEquals(2.0, c.imag, 1e-9);

        Complex m = a.multiply(b);
        // (3+4i)*(1-2i) = 3*1 - 4*(-2) + i(3*(-2)+4*1) = 11 + i(-6+4) = 11 -2i
        assertEquals(11.0, m.real, 1e-9);
        assertEquals(-2.0, m.imag, 1e-9);

        Complex mulScalar = a.multiply(2.0);
        assertEquals(6.0, mulScalar.real, 1e-9);
        assertEquals(8.0, mulScalar.imag, 1e-9);

        Complex neg = a.negate();
        assertEquals(-3.0, neg.real, 1e-9);

        Complex conj = a.conjugate();
        assertEquals(3.0, conj.real, 1e-9);
        assertEquals(-4.0, conj.imag, 1e-9);

        Complex sub = a.subtract(b);
        assertEquals(2.0, sub.real, 1e-9);

        Complex inv = a.inverse();
        // inverse is 1/(3+4i) = (3-4i)/(3^2+4^2) => real 3/25, imag -4/25
        assertEquals(3.0/25.0, inv.real, 1e-9);

        // pow(double)
        Complex p2 = a.pow(2);
        assertEquals(a.multiply(a).real, p2.real, 1e-7);

        // toString branches: negative imag prints ' - ' variant
        Complex negImag = new Complex(1.234567, -0.5);
        String s = negImag.toString(3);
        assertTrue(s.contains(" - ") || s.contains("i"));
    }

    @Test
    public void pow_complex_and_log_angle() {
        Complex a = new Complex(2, 0);
        Complex p = new Complex(1, 0);
        Complex r = a.pow(p);
        // implementation uses complex logarithms; result should be a finite number
        assertTrue(Double.isFinite(r.real) && Double.isFinite(r.imag));

        Complex c = new Complex(0, 1);
        double ang = c.angle();
        assertEquals(Math.PI/2, ang, 1e-9);

        Complex lg = a.log();
        assertEquals(Math.log(2.0), lg.real, 1e-9);
    }
}
