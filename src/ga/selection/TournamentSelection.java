package ga.selection;

import ga.core.Chromosome;
import ga.core.FitnessUtil;
import java.util.*;

public class TournamentSelection<T> implements SelectionMethod<T> {
    private final int tournamentSize;

    public TournamentSelection(int tournamentSize) {
        this.tournamentSize = Math.max(1, tournamentSize);
    }

    public TournamentSelection() {
        this(3);
    }

    @Override
    public List<Chromosome<T>> select(List<Chromosome<T>> population, int count, boolean maximize, Random rng) {
        List<Chromosome<T>> selected = new ArrayList<>(count);

        for (int selectionIndex = 0; selectionIndex < count; selectionIndex++) {

            Chromosome<T> winner = population.get(rng.nextInt(population.size()));

            for (int challengerIndex = 1; challengerIndex < tournamentSize; challengerIndex++) {
                Chromosome<T> challenger = population.get(rng.nextInt(population.size()));
                if (FitnessUtil.better(challenger, winner, maximize)) {
                    winner = challenger;
                }
            }
            selected.add(winner);
        }
        return selected;
    }
}