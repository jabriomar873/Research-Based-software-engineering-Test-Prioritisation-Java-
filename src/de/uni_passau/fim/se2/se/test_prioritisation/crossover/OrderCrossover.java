package de.uni_passau.fim.se2.se.test_prioritisation.crossover;

import de.uni_passau.fim.se2.se.test_prioritisation.encodings.TestOrder;

import java.util.*;

public class OrderCrossover implements Crossover<TestOrder> {

     /**
     * The internal source of randomness.
     */
    private final Random random;

    /**
     * Creates a new order crossover operator.
     *
     * @param random the internal source of randomness
     */
    public OrderCrossover(final Random random) {
        this.random = random;
    }

    /**
     * Combines two parent encodings to create a new offspring encoding using the order crossover operation.
     * The order crossover corresponds to a two-point crossover where the section between two random indices is copied
     * from the first parent and the remaining alleles are added in the order they appear in the second parent.
     * The resulting children must correspond to a valid test order encoding of size n that represents a permutation of tests
     * where each test value in the range [0, n-1] appears exactly once.
     *
     * @param parent1 the first parent encoding
     * @param parent2 the second parent encoding
     * @return the offspring encoding
     */
    @Override
    public TestOrder apply(TestOrder parent1, TestOrder parent2) {
        if (parent1 == null || parent2 == null) {
            throw new NullPointerException("parents must not be null");
        }
        final int n = parent1.size();
        if (n != parent2.size()) {
            throw new IllegalArgumentException("Parent sizes must match");
        }

        int a = random.nextInt(n);
        int b = random.nextInt(n);
        if (a > b) {
            int t = a; a = b; b = t;
        }

        final int[] child = new int[n];
        Arrays.fill(child, -1);

        // copy segment from parent1
        final int[] p1 = parent1.getPositions();
        final int[] p2 = parent2.getPositions();
        for (int i = a; i <= b; i++) {
            child[i] = p1[i];
        }

        // fill remaining from parent2 in order
        int idx = (b + 1) % n;
        for (int i = 0; i < n; i++) {
            int gene = p2[(b + 1 + i) % n];
            // if gene not present in child, place it at next free position
            boolean present = false;
            for (int j = a; j <= b; j++) {
                if (child[j] == gene) { present = true; break; }
            }
            if (!present) {
                // find next free slot (outside [a,b])
                while (idx >= a && idx <= b) {
                    idx = (idx + 1) % n;
                }
                child[idx] = gene;
                idx = (idx + 1) % n;
            }
        }

        return new TestOrder(parent1.getMutation(), child);
    }
}
