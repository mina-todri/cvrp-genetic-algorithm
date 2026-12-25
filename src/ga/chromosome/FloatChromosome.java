package ga.chromosome;

import ga.core.Chromosome;
import java.util.*;

public class FloatChromosome extends Chromosome<Double> {
    private final double[] lower;
    private final double[] upper;

    public FloatChromosome(double[] lower, double[] upper, Random rng) {
        super(new ArrayList<>(Collections.nCopies(lower.length, 0.0)));
        if (lower.length != upper.length) { 
            throw new IllegalArgumentException("bounds length mismatch");
        }
        this.lower = lower.clone(); 
        this.upper = upper.clone();
        randomize(rng);
    }

    public FloatChromosome(int length, double lowerBound, double upperBound, Random rng) {
        this(filledArray(length, lowerBound), filledArray(length, upperBound), rng);
    }

    private FloatChromosome(List<Double> genes, double[] lower, double[] upper) {
        super(genes); 
        this.lower = lower.clone(); 
        this.upper = upper.clone();
    }

    private static double[] filledArray(int length, double value) { 
        double[] result = new double[length];
        Arrays.fill(result, value); 
        return result; 
    }

    @Override public Chromosome<Double> copy() {
        FloatChromosome c = new FloatChromosome(new ArrayList<>(genes), lower, upper);
        copyStateTo(c);
        return c;
    }

    @Override
    public Double randomGene(int i, Random rng) { 
        return lower[i] + rng.nextDouble() * (upper[i] - lower[i]); 
    }

    public double lower(int geneIndex) { 
        return lower[geneIndex]; 
    }

    public double upper(int geneIndex) { 
        return upper[geneIndex]; 
    }

    public double clamp(int geneIndex, double value) { 
        double lowerBound = lower[geneIndex];
        double upperBound = upper[geneIndex];
        return Math.max(lowerBound, Math.min(upperBound, value));
    }
}
