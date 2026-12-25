package ga.mutation;

import ga.core.Chromosome;
import java.util.Random;

public interface MutationMethod<T> {
    void mutate(Chromosome<T> c, Random rng, int generation, int maxGenerations);
}
