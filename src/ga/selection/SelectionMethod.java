package ga.selection;

import ga.core.Chromosome;
import java.util.List;
import java.util.Random;

public interface SelectionMethod<T> {
    /** Picks `count` parents (with replacement) from the population. */
    List<Chromosome<T>> select(List<Chromosome<T>> population, int count, boolean maximize, Random rng);
}
