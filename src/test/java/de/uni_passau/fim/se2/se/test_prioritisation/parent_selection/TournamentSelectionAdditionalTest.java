package de.uni_passau.fim.se2.se.test_prioritisation.parent_selection;

import de.uni_passau.fim.se2.se.test_prioritisation.encodings.TestOrder;
import de.uni_passau.fim.se2.se.test_prioritisation.mutations.ShiftToBeginningMutation;
import de.uni_passau.fim.se2.se.test_prioritisation.fitness_functions.APLC;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;

public class TournamentSelectionAdditionalTest {

    @Test
    public void testTournamentSizeEqualsPopulationSelectsBest() {
        var mut = new ShiftToBeginningMutation(new Random(4));
        boolean[][] m = new boolean[][]{
                {true, false},
                {false, true}
        };
        APLC f = new APLC(m);
        List<TestOrder> pop = new ArrayList<>();
        pop.add(new TestOrder(mut, new int[]{0,1})); // should be better
        pop.add(new TestOrder(mut, new int[]{1,0}));
        TournamentSelection ts = new TournamentSelection(pop.size(), f, new Random(5));
        TestOrder sel = ts.selectParent(pop);
        assertNotNull(sel);
        assertTrue(pop.contains(sel));
    }
}
