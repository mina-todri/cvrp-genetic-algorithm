package ga.mutation;

import ga.chromosome.FloatChromosome;
import ga.core.Chromosome;
import java.util.Random;

public class NonUniformMutation implements MutationMethod<Double> {
    private final double geneMutationRate;
    private final double b;

    public NonUniformMutation(double geneMutationRate, double b) {
        this.geneMutationRate = geneMutationRate;
        this.b = b;
    }

    public NonUniformMutation() {
        this(0.1, 1);
    }

    @Override
    public void mutate(Chromosome<Double> c, Random rng, int generation, int maxGenerations) {
        if (!(c instanceof FloatChromosome)) {
            throw new IllegalArgumentException("NonUniformMutation requires a FloatChromosome");
        }
        FloatChromosome fc = (FloatChromosome) c;

        for (int i = 0; i < fc.size(); i++) {
            if (rng.nextDouble() > geneMutationRate) {
                continue;
            }

            double x = fc.getGene(i);
            double lowerDistance = x - fc.lower(i);
            double upperDistance = fc.upper(i) - x;

            boolean goLeft = rng.nextDouble() <= 0.5;
            double y = goLeft ? lowerDistance : upperDistance;

            double r = rng.nextDouble();
            double delta = y * (1 - Math.pow(r, Math.pow(1 - (double) generation / maxGenerations, b)));

            fc.setGene(i, goLeft ? x - delta : x + delta);
        }
    }
}
