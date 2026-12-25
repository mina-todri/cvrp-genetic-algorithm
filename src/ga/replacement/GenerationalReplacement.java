package ga.replacement;

import ga.core.Chromosome;
import ga.core.FitnessUtil;
import java.util.*;

public class GenerationalReplacement<T> implements ReplacementMethod<T> {
    private final int elitismCount;

    public GenerationalReplacement(int elitismCount) {
        this.elitismCount = Math.max(0, elitismCount);
    }

    public GenerationalReplacement() {
        this(0);
    }

    @Override
    public List<Chromosome<T>> replace(List<Chromosome<T>> population, List<Chromosome<T>> offspring,
                                       boolean maximize, Random rng) {
        int populationSize = population.size();

        List<Chromosome<T>> oldSorted = new ArrayList<>(population);
        oldSorted.sort(FitnessUtil.bestFirst(maximize));

        List<Chromosome<T>> next = new ArrayList<>(populationSize);

        int elites = Math.min(elitismCount, populationSize);
        for (int i = 0; i < elites; i++) {
            next.add(oldSorted.get(i));
        }

        for (Chromosome<T> child : offspring) {
            if (next.size() >= populationSize) {
                break;
            }
            next.add(child);
        }

        int nextOld = elites;
        while (next.size() < populationSize) {
            next.add(oldSorted.get(nextOld++));
        }
        return next;
    }
}
