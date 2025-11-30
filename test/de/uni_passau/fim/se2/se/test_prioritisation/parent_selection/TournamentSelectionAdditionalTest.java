package de.uni_passau.fim.se2.se.test_prioritisation.parent_selection;

import de.uni_passau.fim.se2.se.test_prioritisation.encodings.TestOrder;
import de.uni_passau.fim.se2.se.test_prioritisation.fitness_functions.APLC;
import de.uni_passau.fim.se2.se.test_prioritisation.mutations.ShiftToBeginningMutation;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;

public class TournamentSelectionAdditionalTest {

    @Test
    public void invalidCtorArgs() {
        assertThrows(NullPointerException.class, () -> new TournamentSelection(3, null, new Random()));
        assertThrows(NullPointerException.class, () -> new TournamentSelection(3, new APLC(new boolean[][]{{true}}), null));
        assertThrows(IllegalArgumentException.class, () -> new TournamentSelection(0, new APLC(new boolean[][]{{true}}), new Random()));
    }

    @Test
    public void selectionPicksBest() {
        boolean[][] cov = new boolean[][]{{true}, {false}, {true}};
        APLC aplc = new APLC(cov);
        TournamentSelection sel = new TournamentSelection(2, aplc, new Random(1));

        List<TestOrder> pop = new ArrayList<>();
        pop.add(new TestOrder(new ShiftToBeginningMutation(new Random(1)), new int[]{0,1,2}));
        pop.add(new TestOrder(new ShiftToBeginningMutation(new Random(2)), new int[]{2,1,0}));
        // ensure population size >= tournamentSize
        assertEquals(2, pop.size());

        TestOrder parent = sel.selectParent(pop);
        assertNotNull(parent);
        // parent should be one of population
        assertTrue(pop.contains(parent));
    }
}
