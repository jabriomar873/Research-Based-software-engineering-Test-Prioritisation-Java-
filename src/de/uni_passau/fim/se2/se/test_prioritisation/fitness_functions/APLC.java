package de.uni_passau.fim.se2.se.test_prioritisation.fitness_functions;

import de.uni_passau.fim.se2.se.test_prioritisation.encodings.TestOrder;
import de.uni_passau.fim.se2.se.test_prioritisation.utils.Utils;


/**
 * The Average Percentage of Lines Covered (APLC) fitness function.
 */
public final class APLC implements FitnessFunction<TestOrder> {

    /**
     * The coverage matrix to be used when computing the APLC metric.
     */
    private final boolean[][] coverageMatrix;

    /**
     * Creates a new APLC fitness function with the given coverage matrix.
     *
     * @param coverageMatrix the coverage matrix to be used when computing the APLC metric
     */
    public APLC(final boolean[][] coverageMatrix) {
        if (coverageMatrix == null) {
            throw new NullPointerException("coverageMatrix");
        }
        if (!Utils.isRectangularMatrix(coverageMatrix)) {
            throw new IllegalArgumentException("coverageMatrix must be rectangular");
        }
        this.coverageMatrix = coverageMatrix;
    }


    /**
     * Computes and returns the APLC for the given order of test cases.
     * Orderings that achieve a higher rate of coverage are rewarded with higher values.
     * The APLC ranges between 0.0 and 1.0.
     *
     * @param testOrder the proposed test order for which the fitness value will be computed
     * @return the APLC value of the given test order
     * @throws NullPointerException if {@code null} is given
     */
    @Override
    public double applyAsDouble(final TestOrder testOrder) throws NullPointerException {
        return maximise(testOrder);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public double maximise(TestOrder encoding) throws NullPointerException {
        if (encoding == null) throw new NullPointerException("encoding");
        final int n = encoding.size();
        if (n == 0) return 0.0;

        final int m = coverageMatrix[0].length;
        // consider only lines that have at least one covering test
        int effectiveM = 0;
        double sumTL = 0.0;

        int[] ordering = encoding.getPositions();
        for (int col = 0; col < m; col++) {
            boolean covered = false;
            for (int row = 0; row < coverageMatrix.length; row++) {
                if (coverageMatrix[row][col]) { covered = true; break; }
            }
            if (!covered) continue;
            effectiveM++;
            // find first test in ordering that covers this line
            int TL = 0; // 1-based position
            for (int pos = 0; pos < ordering.length; pos++) {
                int testIndex = ordering[pos];
                if (coverageMatrix[testIndex][col]) {
                    TL = pos + 1;
                    break;
                }
            }
            // if no test covers it (shouldn't happen due to covered check) skip
            if (TL == 0) continue;
            sumTL += TL;
        }

        if (effectiveM == 0) return 0.0;

        double aplc = 1.0 - (sumTL / (n * (double) effectiveM)) + (1.0 / (2.0 * n));
        if (aplc < 0.0) aplc = 0.0;
        if (aplc > 1.0) aplc = 1.0;
        return aplc;

    }

    /**
     * {@inheritDoc}
     */
    @Override
    public double minimise(TestOrder encoding) throws NullPointerException {
        // For minimisation-based algorithms (energy), we invert the APLC
        return 1.0 - maximise(encoding);

    }
}
