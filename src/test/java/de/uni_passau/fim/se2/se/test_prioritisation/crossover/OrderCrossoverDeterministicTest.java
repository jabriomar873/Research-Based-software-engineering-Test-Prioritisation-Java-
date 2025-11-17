package de.uni_passau.fim.se2.se.test_prioritisation.crossover;

import de.uni_passau.fim.se2.se.test_prioritisation.encodings.TestOrder;
import de.uni_passau.fim.se2.se.test_prioritisation.mutations.ShiftToBeginningMutation;
import de.uni_passau.fim.se2.se.test_prioritisation.crossover.OrderCrossover;
import org.junit.jupiter.api.Test;

import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;

public class OrderCrossoverDeterministicTest {

    @Test
    public void testDeterministicChildMatchesManual() {
        int[] p1arr = new int[]{0,1,2,3,4};
        int[] p2arr = new int[]{4,3,2,1,0};
        var mut = new ShiftToBeginningMutation(new Random(42));
        TestOrder p1 = new TestOrder(mut, p1arr);
        TestOrder p2 = new TestOrder(mut, p2arr);

        // use a Random with known seed and replicate the random choices
        Random r = new Random(7);
        OrderCrossover ox = new OrderCrossover(r);

        // compute expected a,b using same seed
        Random r2 = new Random(7);
        int n = p1.size();
        int a = r2.nextInt(n);
        int b = r2.nextInt(n);
        if (a > b) { int t = a; a = b; b = t; }

        TestOrder child = ox.apply(p1, p2);
        int[] got = child.getPositions();

        // build expected child manually using same algorithm
        int[] expected = new int[n];
        for (int i = 0; i < n; i++) expected[i] = -1;
        for (int i = a; i <= b; i++) expected[i] = p1arr[i];
        int idx = (b + 1) % n;
        for (int i = 0; i < n; i++) {
            int gene = p2arr[(b + 1 + i) % n];
            boolean present = false;
            for (int j = a; j <= b; j++) if (expected[j] == gene) { present = true; break; }
            if (!present) {
                while (idx >= a && idx <= b) idx = (idx + 1) % n;
                expected[idx] = gene;
                idx = (idx + 1) % n;
            }
        }

        assertArrayEquals(expected, got);
    }
}
