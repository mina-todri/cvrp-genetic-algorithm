package ga.crossover;

import ga.core.Chromosome;
import java.util.List;
import java.util.Random;

public interface CrossoverMethod<T> {
    List<Chromosome<T>> crossover(Chromosome<T> p1, Chromosome<T> p2, Random rng);
}
