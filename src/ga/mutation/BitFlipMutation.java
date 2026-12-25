package ga.mutation;

import ga.core.Chromosome;
import java.util.Random;

public class BitFlipMutation implements MutationMethod<Boolean> {
    private final double geneMutationRate;

    public BitFlipMutation(double geneMutationRate) {
        this.geneMutationRate = geneMutationRate;
    }

    public BitFlipMutation() {
        this(0.1);
    }

    @Override
    public void mutate(Chromosome<Boolean> c, Random rng, int generation, int maxGenerations) {
        for (int i = 0; i < c.size(); i++) {
            double r = rng.nextDouble();

            if (r <= geneMutationRate) {
                c.setGene(i, !c.getGene(i));
            }
        }
    }
}
