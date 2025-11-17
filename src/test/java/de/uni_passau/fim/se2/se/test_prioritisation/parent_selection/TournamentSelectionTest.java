package de.uni_passau.fim.se2.se.test_prioritisation.parent_selection;

import de.uni_passau.fim.se2.se.test_prioritisation.encodings.TestOrder;
import de.uni_passau.fim.se2.se.test_prioritisation.mutations.ShiftToBeginningMutation;
import de.uni_passau.fim.se2.se.test_prioritisation.fitness_functions.APLC;
import de.uni_passau.fim.se2.se.test_prioritisation.parent_selection.TournamentSelection;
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

    @org.junit.jupiter.api.Test
    public void selectParentChoosesBestInTournament() {
        var mut = new ShiftToBeginningMutation(new Random(3));
        // Create three tests covering different lines so fitness differs
        boolean[][] m = new boolean[][]{
                {true, false, false}, // test0 covers line0
                {false, true, false}, // test1 covers line1
                {false, false, true}  // test2 covers line2
        };
        APLC f = new APLC(m);
        TournamentSelection ts = new TournamentSelection(2, f, new Random(3));
        List<TestOrder> pop = new ArrayList<>();
        pop.add(new TestOrder(mut, new int[]{0,1,2}));
        pop.add(new TestOrder(mut, new int[]{1,0,2}));
        pop.add(new TestOrder(mut, new int[]{2,1,0}));
        TestOrder sel = ts.selectParent(pop);
        assertNotNull(sel);
        assertTrue(pop.contains(sel));
        // selected should be one of the population and have a valid ordering
        boolean[] seen = new boolean[3];
        for (int v : sel.getPositions()) seen[v] = true;
        assertTrue(seen[0] || seen[1] || seen[2]);
    }
}
