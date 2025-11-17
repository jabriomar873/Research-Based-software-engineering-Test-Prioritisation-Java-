package de.uni_passau.fim.se2.se.test_prioritisation.parent_selection;

import de.uni_passau.fim.se2.se.test_prioritisation.encodings.TestOrder;
import de.uni_passau.fim.se2.se.test_prioritisation.mutations.ShiftToBeginningMutation;
import de.uni_passau.fim.se2.se.test_prioritisation.fitness_functions.APLC;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;

public class TournamentSelectionTest {

    @Test
    public void tournamentTooLargeThrows() {
        var mut = new ShiftToBeginningMutation(new Random(1));
        boolean[][] m = new boolean[][]{{true}};
        APLC f = new APLC(m);
        TournamentSelection ts = new TournamentSelection(5, f, new Random(1));
        List<TestOrder> pop = new ArrayList<>();
        pop.add(new TestOrder(mut, new int[]{0}));
        assertThrows(IllegalArgumentException.class, () -> ts.selectParent(pop));
    }

    @Test
    public void selectParentReturnsFromPopulation() {
        var mut = new ShiftToBeginningMutation(new Random(1));
        boolean[][] m = new boolean[][]{{true}};
        APLC f = new APLC(m);
        TournamentSelection ts = new TournamentSelection(1, f, new Random(1));
        List<TestOrder> pop = new ArrayList<>();
        var t = new TestOrder(mut, new int[]{0});
        pop.add(t);
        TestOrder sel = ts.selectParent(pop);
        assertNotNull(sel);
        assertTrue(pop.contains(sel));
    }
}
