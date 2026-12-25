package ga.replacement;

import ga.core.Chromosome;
import java.util.List;
import java.util.Random;

public interface ReplacementMethod<T> {
    List<Chromosome<T>> replace(List<Chromosome<T>> population, List<Chromosome<T>> offspring, boolean maximize, Random rng);
}
