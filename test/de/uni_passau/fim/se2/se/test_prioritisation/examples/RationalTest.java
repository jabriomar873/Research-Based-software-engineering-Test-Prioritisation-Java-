package de.uni_passau.fim.se2.se.test_prioritisation.examples;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class RationalTest {

    @Test
    public void constructor_and_gcd_and_equals() {
        assertThrows(ArithmeticException.class, () -> new Rational(1, 0));

        Rational r = new Rational(2, -4);
        // normalize currently moves sign to denominator; reduce should give 1/2
        r.reduce();
        assertEquals(1, r.num());
        assertEquals(2, r.denom());

        Rational a = new Rational(1, 2);
        Rational b = new Rational(2, 4);
        assertTrue(a.equals(b));

        // gcd negative values
        assertEquals(5, new Rational(5, 7).gcd(5, -10));
    }

    @Test
    public void arithmetic_ops_add_sub_mul_div_and_reduce() {
        Rational x = new Rational(1, 3);
        Rational y = new Rational(1, 6);
        x.add(y); // 1/3 + 1/6 = 1/2
        x.reduce();
        assertEquals(1, x.num());
        assertEquals(2, x.denom());

        Rational p = new Rational(3,4);
        Rational q = new Rational(1,2);
        p.sub(q);
        p.reduce();
        // 3/4 - 1/2 = 1/4
        assertEquals(1, p.num());
        assertEquals(4, p.denom());

        Rational m = new Rational(2,3);
        m.mul(new Rational(3,4));
        m.reduce();
        assertEquals(1, m.num());
        assertEquals(2, m.denom());

        Rational d = new Rational(3,4);
        d.div(new Rational(3,2));
        d.reduce();
        assertEquals(1, d.num());
        assertEquals(2, d.denom());
    }
}
