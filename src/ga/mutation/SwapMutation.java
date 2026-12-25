package ga.mutation;

import ga.core.Chromosome;
import java.util.Random;

public class SwapMutation<T> implements MutationMethod<T> {

    @Override
    public void mutate(Chromosome<T> c, Random rng, int generation, int maxGenerations) {
        if (c.size() < 2) {
            return;
        }

        int first = rng.nextInt(c.size());
        int second = rng.nextInt(c.size());

        while (second == first) {
            second = rng.nextInt(c.size());
        }

        T temp = c.getGene(first);
        c.setGene(first, c.getGene(second));
        c.setGene(second, temp);
    }
}
