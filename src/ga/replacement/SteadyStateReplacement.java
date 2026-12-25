package ga.replacement;

import ga.core.Chromosome;
import ga.core.FitnessUtil;
import java.util.*;

public class SteadyStateReplacement<T> implements ReplacementMethod<T> {

    @Override
    public List<Chromosome<T>> replace(List<Chromosome<T>> population, List<Chromosome<T>> offspring,
                                       boolean maximize, Random rng) {
        int populationSize = population.size();
        int replacedCount = Math.min(offspring.size(), populationSize);

        List<Chromosome<T>> oldSorted = new ArrayList<>(population);
        oldSorted.sort(FitnessUtil.bestFirst(maximize));

        List<Chromosome<T>> next = new ArrayList<>(oldSorted.subList(0, populationSize - replacedCount));
        next.addAll(offspring.subList(0, replacedCount));
        return next;
    }
}
