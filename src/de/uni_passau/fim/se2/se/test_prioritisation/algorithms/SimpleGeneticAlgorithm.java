package de.uni_passau.fim.se2.se.test_prioritisation.algorithms;

import de.uni_passau.fim.se2.se.test_prioritisation.crossover.Crossover;
import de.uni_passau.fim.se2.se.test_prioritisation.encodings.Encoding;
import de.uni_passau.fim.se2.se.test_prioritisation.encodings.EncodingGenerator;
import de.uni_passau.fim.se2.se.test_prioritisation.fitness_functions.FitnessFunction;
import de.uni_passau.fim.se2.se.test_prioritisation.parent_selection.ParentSelection;
import de.uni_passau.fim.se2.se.test_prioritisation.stopping_conditions.StoppingCondition;

import java.util.Random;
import java.util.List;

public final class SimpleGeneticAlgorithm<E extends Encoding<E>> implements SearchAlgorithm<E> {

    private final StoppingCondition stoppingCondition;
    private final EncodingGenerator<E> encodingGenerator;
    private final FitnessFunction<E> fitnessFunction;
    private final Crossover<E> crossover;
    private final ParentSelection<E> parentSelection;
    

    private final int populationSize = 50;
    /**
     * Creates a new simple genetic algorithm with the given components.
     *
     * @param stoppingCondition the stopping condition to be used by the genetic algorithm
     * @param encodingGenerator the encoding generator used to create the initial population
     * @param fitnessFunction   the fitness function used to evaluate the quality of the individuals in the population
     * @param crossover         the crossover operator used to create offspring from parents
     * @param parentSelection   the parent selection operator used to select parents for the next generation
     * @param random            the source of randomness for this algorithm
     */
    public SimpleGeneticAlgorithm(
            final StoppingCondition stoppingCondition,
            final EncodingGenerator<E> encodingGenerator,
            final FitnessFunction<E> fitnessFunction,
            final Crossover<E> crossover,
            final ParentSelection<E> parentSelection,
            final Random random) {
        if (stoppingCondition == null || encodingGenerator == null || fitnessFunction == null || crossover == null || parentSelection == null || random == null) {
            throw new NullPointerException("Arguments must not be null");
        }
        this.stoppingCondition = stoppingCondition;
        this.encodingGenerator = encodingGenerator;
        this.fitnessFunction = fitnessFunction;
        this.crossover = crossover;
        this.parentSelection = parentSelection;
    }

    /**
     * Runs the genetic algorithm to find a solution to the given problem.
     *
     * @return the best individual found by the genetic algorithm
     */
    @Override
    public E findSolution() {
        stoppingCondition.notifySearchStarted();

        // initialize population
        List<E> population = new java.util.ArrayList<>();
        for (int i = 0; i < populationSize; i++) {
            E ind = encodingGenerator.get();
            population.add(ind);
            stoppingCondition.notifyFitnessEvaluation();
        }

        // evaluate initial best
        E best = null;
        double bestVal = Double.NEGATIVE_INFINITY;
        for (E ind : population) {
            double v = fitnessFunction.maximise(ind);
            if (v > bestVal || best == null) {
                best = ind;
                bestVal = v;
            }
        }

        // generational loop
        while (!stoppingCondition.searchMustStop()) {
            List<E> newPop = new java.util.ArrayList<>();
            // elitism: carry best forward
            if (best != null) newPop.add(best);

            while (newPop.size() < populationSize && !stoppingCondition.searchMustStop()) {
                E p1 = parentSelection.selectParent(population);
                E p2 = parentSelection.selectParent(population);
                E child = crossover.apply(p1, p2);
                // apply mutation once
                child = child.deepCopy().mutate();
                stoppingCondition.notifyFitnessEvaluation();
                newPop.add(child);
                double v = fitnessFunction.maximise(child);
                if (v > bestVal) {
                    best = child;
                    bestVal = v;
                }
            }

            population = newPop;
        }

        return best;
    }

    @Override
    public StoppingCondition getStoppingCondition() {
        return stoppingCondition;
    }
}
